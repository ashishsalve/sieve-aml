package dev.sieve.ingest.nz;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import dev.sieve.core.ListIngestionException;
import dev.sieve.core.model.EntityType;
import dev.sieve.core.model.ListSource;
import dev.sieve.core.model.NameInfo;
import dev.sieve.core.model.SanctionedEntity;
import java.io.ByteArrayOutputStream;
import java.net.URI;
import java.net.http.HttpClient;
import java.time.LocalDate;
import java.util.List;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.junit.jupiter.api.Test;

class NzRussiaProviderTest {

    private static final String[] HEADER = {
        "Unique Identifier",
        "Type",
        "First name",
        "Middle name(s)",
        "Last name",
        "Alias/Alternate Spellings",
        "DOB",
        "Place of Birth",
        "Citizenship",
        "Citizenship 2"
    };

    @Test
    void shouldReadPersonsAndCompaniesWhenRowsFollowTheHeader() throws Exception {
        List<SanctionedEntity> entities = parse();

        assertThat(entities)
                .extracting(e -> e.primaryName().fullName())
                .containsExactly(
                        "Ivan Petrovich Primerov",
                        "Olga Primerova",
                        "Pavel Primerov",
                        "Example Holding",
                        "Example Bank");
        assertThat(entities)
                .extracting(SanctionedEntity::entityType)
                .containsExactly(
                        EntityType.INDIVIDUAL,
                        EntityType.INDIVIDUAL,
                        EntityType.INDIVIDUAL,
                        EntityType.ENTITY,
                        EntityType.ENTITY);
        assertThat(entities)
                .extracting(SanctionedEntity::id)
                .containsExactly("nz-IND-1", "nz-IND-2", "nz-IND-3", "nz-ENT-1", "nz-7");
        assertThat(entities)
                .allSatisfy(
                        e -> {
                            assertThat(e.listSource()).isEqualTo(ListSource.NZ_RUSSIA);
                            assertThat(e.programs().get(0).code()).isEqualTo("NZ-RSA2022");
                        });
    }

    @Test
    void shouldSkipRowsWhenTypeIsAssetOrTotal() throws Exception {
        assertThat(parse())
                .extracting(e -> e.primaryName().fullName())
                .doesNotContain("Example Yacht", "12");
    }

    @Test
    void shouldReadPersonalDetailsWhenColumnsAreFilled() throws Exception {
        SanctionedEntity person = parse().get(0);

        assertThat(person.primaryName().givenName()).isEqualTo("Ivan");
        assertThat(person.primaryName().familyName()).isEqualTo("Primerov");
        assertThat(person.aliases())
                .extracting(NameInfo::fullName)
                .containsExactly("Иван Примеров", "Iwan Primerow");
        assertThat(person.nationalities()).containsExactly("Russia", "Belarus");
        assertThat(person.placesOfBirth()).containsExactly("Minsk");
    }

    @Test
    void shouldReadDateOfBirthWhenCellIsText() throws Exception {
        List<SanctionedEntity> entities = parse();

        assertThat(entities.get(0).datesOfBirth()).containsExactly(LocalDate.of(1970, 5, 20));
        assertThat(entities.get(1).datesOfBirth()).containsExactly(LocalDate.of(1965, 12, 1));
    }

    @Test
    void shouldReadDateOfBirthWhenCellIsAnExcelDate() throws Exception {
        assertThat(parse().get(2).datesOfBirth()).containsExactly(LocalDate.of(1981, 2, 3));
    }

    @Test
    void shouldFailWhenFileIsNotAWorkbook() {
        assertThatThrownBy(() -> provider().parseResponse(new byte[] {1, 2, 3}))
                .isInstanceOf(ListIngestionException.class)
                .hasMessageContaining("Failed to parse NZ Russia XLSX");
    }

    private static List<SanctionedEntity> parse() throws Exception {
        return provider().parseResponse(workbook());
    }

    private static NzRussiaProvider provider() {
        return new NzRussiaProvider(URI.create("http://localhost"), HttpClient.newHttpClient());
    }

    private static byte[] workbook() throws Exception {
        try (XSSFWorkbook workbook = new XSSFWorkbook();
                ByteArrayOutputStream out = new ByteArrayOutputStream()) {
            Sheet sheet = workbook.createSheet("Register");
            row(sheet, 0, "Russia Sanctions Register");
            row(sheet, 2, HEADER);
            row(
                    sheet,
                    3,
                    "IND-1",
                    "Individual",
                    "Ivan",
                    "Petrovich",
                    "Primerov",
                    "Иван Примеров; Iwan Primerow",
                    "20/05/1970",
                    "Minsk",
                    "Russia",
                    "Belarus");
            row(sheet, 4, "IND-2", "Individual", "Olga", "", "Primerova", "", "1965-12-01");
            row(sheet, 5, "IND-3", "Individual", "Pavel", "", "Primerov");
            Cell date = sheet.getRow(5).createCell(6);
            date.setCellValue(LocalDate.of(1981, 2, 3));
            CellStyle style = workbook.createCellStyle();
            style.setDataFormat(workbook.createDataFormat().getFormat("dd/mm/yyyy"));
            date.setCellStyle(style);
            row(sheet, 6, "ENT-1", "Entity", "", "", "Example Holding");
            row(sheet, 7, "", "Bank", "", "", "Example Bank");
            // A number cell is read as a whole number: "7", not "7.0".
            sheet.getRow(7).getCell(0).setCellValue(7);
            row(sheet, 8, "AST-1", "Asset", "", "", "Example Yacht");
            row(sheet, 9, "", "Total", "", "", "12");
            workbook.write(out);
            return out.toByteArray();
        }
    }

    private static void row(Sheet sheet, int index, String... values) {
        Row row = sheet.createRow(index);
        for (int i = 0; i < values.length; i++) {
            row.createCell(i).setCellValue(values[i]);
        }
    }
}

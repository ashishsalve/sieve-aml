package dev.sieve.ingest.be;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import dev.sieve.core.ListIngestionException;
import dev.sieve.core.model.EntityType;
import dev.sieve.core.model.ListSource;
import dev.sieve.core.model.SanctionedEntity;
import java.io.InputStream;
import java.net.URI;
import java.net.http.HttpClient;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.List;
import org.junit.jupiter.api.Test;

class BeFodProviderTest {

    @Test
    void shouldReadPersonsAndCompaniesWhenFileIsValid() throws Exception {
        List<SanctionedEntity> entities = parseSample();

        assertThat(entities)
                .extracting(e -> e.primaryName().fullName())
                .containsExactly("Jan Voorbeeld", "Example \"Trading\"; Holding", "Anna Testova");
        assertThat(entities)
                .extracting(SanctionedEntity::entityType)
                .containsExactly(EntityType.INDIVIDUAL, EntityType.ENTITY, EntityType.INDIVIDUAL);
        assertThat(entities)
                .extracting(SanctionedEntity::id)
                .containsExactly("be-0", "be-1", "be-3");
        assertThat(entities)
                .allSatisfy(e -> assertThat(e.listSource()).isEqualTo(ListSource.BE_FOD));
    }

    @Test
    void shouldReadPersonalDetailsWhenColumnsAreFilled() throws Exception {
        SanctionedEntity person = parseSample().get(0);

        assertThat(person.primaryName().givenName()).isEqualTo("Jan");
        assertThat(person.primaryName().familyName()).isEqualTo("Voorbeeld");
        assertThat(person.placesOfBirth()).containsExactly("Gent");
        assertThat(person.nationalities()).containsExactly("BE");
        assertThat(person.programs().get(0).code()).isEqualTo("TERR");
    }

    @Test
    void shouldReadTwoDigitBirthYearAsPastYear() throws Exception {
        List<SanctionedEntity> entities = parseSample();

        assertThat(entities.get(0).datesOfBirth()).containsExactly(LocalDate.of(1955, 2, 1));
        assertThat(entities.get(1).datesOfBirth()).isEmpty();
        assertThat(entities.get(2).datesOfBirth()).containsExactly(LocalDate.of(2001, 12, 31));
    }

    @Test
    void shouldUseRegulationAsProgrammeWhenEmbargoIsEmpty() throws Exception {
        assertThat(parseSample().get(1).programs().get(0).code()).isEqualTo("2023/1214 (OJ L159)");
    }

    @Test
    void shouldFailWhenHeaderIsUnexpected() {
        byte[] page = "<html>maintenance</html>".getBytes(StandardCharsets.UTF_8);

        assertThatThrownBy(() -> provider().parseResponse(page))
                .isInstanceOf(ListIngestionException.class)
                .hasMessageContaining("Unexpected CSV header");
    }

    private static List<SanctionedEntity> parseSample() throws Exception {
        try (InputStream in = BeFodProviderTest.class.getResourceAsStream("/be_fod_sample.csv")) {
            return provider().parseResponse(in.readAllBytes());
        }
    }

    private static BeFodProvider provider() {
        return new BeFodProvider(URI.create("http://localhost"), HttpClient.newHttpClient());
    }
}

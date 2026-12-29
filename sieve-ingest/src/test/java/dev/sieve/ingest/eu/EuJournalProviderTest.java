package dev.sieve.ingest.eu;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import dev.sieve.core.ListIngestionException;
import dev.sieve.core.model.EntityType;
import dev.sieve.core.model.ListSource;
import dev.sieve.core.model.NameInfo;
import dev.sieve.core.model.NameType;
import dev.sieve.core.model.SanctionedEntity;
import dev.sieve.core.model.SanctionsProgram;
import java.io.InputStream;
import java.net.URI;
import java.net.http.HttpClient;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.List;
import org.junit.jupiter.api.Test;

class EuJournalProviderTest {

    @Test
    void shouldReadPersonsAndCompaniesWhenFileIsValid() throws Exception {
        List<SanctionedEntity> entities = parseSample();

        assertThat(entities)
                .extracting(SanctionedEntity::id)
                .containsExactly("eu-oj-9100", "eu-oj-9200", "eu-oj-EU.9.300");
        assertThat(entities)
                .extracting(e -> e.primaryName().fullName())
                .containsExactly("Ivan Petrovich Primerov", "Example Trading GmbH", "Test Person");
        assertThat(entities)
                .extracting(SanctionedEntity::entityType)
                .containsExactly(EntityType.INDIVIDUAL, EntityType.ENTITY, EntityType.INDIVIDUAL);
        assertThat(entities)
                .allSatisfy(e -> assertThat(e.listSource()).isEqualTo(ListSource.EU_JOURNAL));
    }

    @Test
    void shouldKeepFurtherNamesAsAliasesWhenEntryHasSeveral() throws Exception {
        SanctionedEntity person = parseSample().get(0);

        assertThat(person.primaryName().givenName()).isEqualTo("Ivan");
        assertThat(person.primaryName().familyName()).isEqualTo("Primerov");
        assertThat(person.aliases())
                .extracting(NameInfo::fullName)
                .containsExactly("Иван Петрович Примеров", "Iwan Primerow");
        assertThat(person.aliases()).extracting(NameInfo::nameType).containsOnly(NameType.AKA);
    }

    @Test
    void shouldReadPersonalDetailsWhenEntryHasThem() throws Exception {
        SanctionedEntity person = parseSample().get(0);

        assertThat(person.datesOfBirth()).containsExactly(LocalDate.of(1970, 5, 20));
        assertThat(person.nationalities()).containsExactly("RU", "BY");
    }

    @Test
    void shouldReadEveryProgrammeWhenEntryHasSeveralRegulations() throws Exception {
        SanctionedEntity company = parseSample().get(1);

        assertThat(company.programs())
                .extracting(SanctionsProgram::code)
                .containsExactly("RUS", "CRIMEA");
        assertThat(company.datesOfBirth()).isEmpty();
        assertThat(company.nationalities()).isEmpty();
    }

    @Test
    void shouldLeaveDateOfBirthEmptyWhenOnlyYearIsGiven() throws Exception {
        assertThat(parseSample().get(2).datesOfBirth()).isEmpty();
    }

    @Test
    void shouldFailWhenXmlIsBroken() {
        byte[] broken = "<export><sanctionEntity>".getBytes(StandardCharsets.UTF_8);

        assertThatThrownBy(() -> provider().parseResponse(broken))
                .isInstanceOf(ListIngestionException.class)
                .hasMessageContaining("Failed to parse EU Journal XML");
    }

    private static List<SanctionedEntity> parseSample() throws Exception {
        try (InputStream in =
                EuJournalProviderTest.class.getResourceAsStream("/eu_journal_sample.xml")) {
            return provider().parseResponse(in.readAllBytes());
        }
    }

    private static EuJournalProvider provider() {
        return new EuJournalProvider(URI.create("http://localhost"), HttpClient.newHttpClient());
    }
}

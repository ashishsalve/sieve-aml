package dev.sieve.ingest.pl;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import dev.sieve.core.ListIngestionException;
import dev.sieve.core.model.EntityType;
import dev.sieve.core.model.ListSource;
import dev.sieve.core.model.SanctionedEntity;
import java.io.InputStream;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.List;
import org.junit.jupiter.api.Test;

class PlMswiaProviderTest {

    @Test
    void shouldReadPersonsAndCompaniesWhenPageHasBothTables() throws Exception {
        List<SanctionedEntity> entities = fetchSample();

        assertThat(entities)
                .extracting(e -> e.primaryName().fullName())
                .containsExactly("PRZYKŁADOWY Jan", "TESTOWA Anna", "Spółka \"Test & Syn\"");
        assertThat(entities)
                .extracting(SanctionedEntity::entityType)
                .containsExactly(EntityType.INDIVIDUAL, EntityType.INDIVIDUAL, EntityType.ENTITY);
        assertThat(entities)
                .extracting(SanctionedEntity::id)
                .containsExactly("pl-osoby-0", "pl-osoby-1", "pl-podmioty-0");
        assertThat(entities)
                .allSatisfy(
                        e -> {
                            assertThat(e.listSource()).isEqualTo(ListSource.PL_MSWIA);
                            assertThat(e.programs().get(0).code()).isEqualTo("PL MSWiA");
                        });
    }

    @Test
    void shouldStoreListingDateAsListedDateWhenRowHasOne() throws Exception {
        List<SanctionedEntity> entities = fetchSample();

        assertThat(entities)
                .extracting(SanctionedEntity::listedDate)
                .containsExactly(
                        Instant.parse("2022-04-26T00:00:00Z"),
                        null,
                        Instant.parse("2023-12-05T00:00:00Z"));
        assertThat(entities).allSatisfy(e -> assertThat(e.datesOfBirth()).isEmpty());
    }

    @Test
    void shouldFailWhenPageIsNotFound() {
        assertThatThrownBy(() -> fetch(404, ""))
                .isInstanceOf(ListIngestionException.class)
                .hasMessageContaining("status=404");
    }

    private static List<SanctionedEntity> fetchSample() throws Exception {
        try (InputStream in =
                PlMswiaProviderTest.class.getResourceAsStream("/pl_mswia_sample.html")) {
            return fetch(200, new String(in.readAllBytes(), StandardCharsets.UTF_8));
        }
    }

    @SuppressWarnings("unchecked")
    private static List<SanctionedEntity> fetch(int status, String body) throws Exception {
        HttpResponse<String> response = mock(HttpResponse.class);
        when(response.statusCode()).thenReturn(status);
        when(response.body()).thenReturn(body);
        HttpClient client = mock(HttpClient.class);
        doReturn(response).when(client).send(any(HttpRequest.class), any());
        return new PlMswiaProvider(URI.create("https://example.test/pl"), client).fetch();
    }
}

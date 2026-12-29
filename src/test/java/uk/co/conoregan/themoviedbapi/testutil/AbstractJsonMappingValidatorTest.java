package uk.co.conoregan.themoviedbapi.testutil;

import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Set;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import uk.co.conoregan.themoviedbapi.model.certifications.CertificationResults;
import uk.co.conoregan.themoviedbapi.model.configuration.Country;
import uk.co.conoregan.themoviedbapi.model.core.MovieResultsPage;
import uk.co.conoregan.themoviedbapi.model.core.multi.MultiResultsPage;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static uk.co.conoregan.themoviedbapi.testutil.ValidatorConfig.MOVIE_RESULTS_WITHOUT_ORIGIN_COUNTRY;
import static uk.co.conoregan.themoviedbapi.util.JsonUtil.OBJECT_MAPPER;

/**
 * Tests response validation through the same helper used by the API tests.
 */
class AbstractJsonMappingValidatorTest {
    @Test
    void reportsUnknownFieldOnSecondDiscoverMovie() throws IOException {
        JsonNode response = OBJECT_MAPPER.readTree(TestUtils.readTestFile("api_responses/discover/movies.json"));
        ((ObjectNode) response.at("/results/1")).put("unexpected_movie_field", true);
        MovieResultsPage movies = OBJECT_MAPPER.treeToValue(response, MovieResultsPage.class);
        assertEquals(20, movies.getResults().size());

        AssertionError failure = assertThrows(AssertionError.class,
            () -> TestUtils.validateAbstractJsonMappingFields(movies, MOVIE_RESULTS_WITHOUT_ORIGIN_COUNTRY));
        assertTrue(failure.getMessage().contains("results[1].unexpected_movie_field"), failure::getMessage);
    }

    @Test
    void reportsIndexesForListsReturnedDirectly() throws IOException {
        JsonNode response = OBJECT_MAPPER.readTree(TestUtils.readTestFile("api_responses/configuration/countries.json"));
        ((ObjectNode) response.get(1)).put("unexpected_country", true);
        List<Country> countries = OBJECT_MAPPER.readerForListOf(Country.class).readValue(response);

        AssertionError failure = assertThrows(AssertionError.class, () -> TestUtils.validateAbstractJsonMappingFields(countries));
        assertTrue(failure.getMessage().contains("$[1].unexpected_country"), failure::getMessage);
    }

    @Test
    void rejectsAnEmptyListReturnedDirectly() {
        AssertionError failure = assertThrows(AssertionError.class, () -> TestUtils.validateAbstractJsonMappingFields(List.of()));
        assertTrue(failure.getMessage().contains("Empty collections"), failure::getMessage);
    }

    @ParameterizedTest
    @CsvSource({
        "poster_path, results.posterPath",
        "genre_ids, results.genreIds"
    })
    void onlyTheSampleMovieMustHaveAllFixtureFields(String omittedField, String expectedPath) throws IOException {
        JsonNode response = OBJECT_MAPPER.readTree(TestUtils.readTestFile("api_responses/discover/movies.json"));
        ((ObjectNode) response.at("/results/1")).remove(omittedField);
        MovieResultsPage movies = OBJECT_MAPPER.treeToValue(response, MovieResultsPage.class);
        TestUtils.validateAbstractJsonMappingFields(movies, MOVIE_RESULTS_WITHOUT_ORIGIN_COUNTRY);

        Collections.swap(movies.getResults(), 0, 1);
        AssertionError failure = assertThrows(AssertionError.class,
            () -> TestUtils.validateAbstractJsonMappingFields(movies, MOVIE_RESULTS_WITHOUT_ORIGIN_COUNTRY));
        assertTrue(failure.getMessage().contains(expectedPath), failure::getMessage);
    }

    @Test
    void reportsBothMovieAndNestedPersonFieldsInMixedSearchResults() throws IOException {
        JsonNode response = OBJECT_MAPPER.readTree(TestUtils.readTestFile("api_responses/search/multi.json"));
        ((ObjectNode) response.at("/results/1")).put("unexpected_movie_field", true);
        ((ObjectNode) response.at("/results/3/known_for/2")).put("unexpected_credit_field", true);
        MultiResultsPage results = OBJECT_MAPPER.treeToValue(response, MultiResultsPage.class);

        AssertionError failure = assertThrows(AssertionError.class, () -> TestUtils.validateAbstractJsonMappingFields(results));
        assertTrue(failure.getMessage().contains("results[1].unexpected_movie_field"), failure::getMessage);
        assertTrue(failure.getMessage().contains("results[3].knownFor[2].unexpected_credit_field"), failure::getMessage);
    }

    @Test
    void literalJsonKeyCannotMatchAnExpectedNestedField() throws IOException {
        CertificationResults results = OBJECT_MAPPER.readValue("""
            {
                "certifications": {"AU": [{"extra": true}]},
                "certifications[AU][0].extra": true
            }
            """, CertificationResults.class);
        ValidatorConfig config = ValidatorConfig.builder()
            .expectedUnknownFields(Set.of("$.certifications[AU][0].extra"))
            .build();

        AssertionError failure = assertThrows(AssertionError.class, () -> TestUtils.validateAbstractJsonMappingFields(results, config));
        assertTrue(failure.getMessage().contains("$[\"certifications[AU][0].extra\"]"), failure::getMessage);
    }

    @Test
    void reportsExpectedUnknownFieldsThatAreNoLongerPresent() throws IOException {
        String response = TestUtils.readTestFile("api_responses/certifications/movie.json");
        CertificationResults results = OBJECT_MAPPER.readValue(response, CertificationResults.class);
        ValidatorConfig config = ValidatorConfig.builder()
            .expectedUnknownFields(Set.of("$.certifications[AU][1].extra"))
            .build();

        AssertionError failure = assertThrows(AssertionError.class, () -> TestUtils.validateAbstractJsonMappingFields(results, config));
        assertTrue(failure.getMessage().contains("$.certifications[AU][1].extra"), failure::getMessage);
    }

    @Test
    void expectedUnknownFieldOnlyAppliesToTheSpecifiedMapEntryAndIndex() throws IOException {
        JsonNode response = OBJECT_MAPPER.readTree(TestUtils.readTestFile("api_responses/certifications/movie.json"));
        ((ObjectNode) response.at("/certifications/AU/1")).put("extra", true);
        ((ObjectNode) response.at("/certifications/AU/2")).put("extra", true);
        ((ObjectNode) response.at("/certifications/GB/1")).put("extra", true);
        CertificationResults results = OBJECT_MAPPER.treeToValue(response, CertificationResults.class);
        ValidatorConfig config = ValidatorConfig.builder()
            .expectedUnknownFields(Set.of("$.certifications[AU][1].extra"))
            .build();

        AssertionError failure = assertThrows(AssertionError.class, () -> TestUtils.validateAbstractJsonMappingFields(results, config));
        assertTrue(failure.getMessage().contains("certifications[AU][2].extra"), failure::getMessage);
        assertTrue(failure.getMessage().contains("certifications[GB][1].extra"), failure::getMessage);
        assertFalse(failure.getMessage().contains("certifications[AU][1].extra"), failure::getMessage);
    }
}

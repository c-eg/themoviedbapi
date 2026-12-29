package uk.co.conoregan.themoviedbapi;

import java.io.IOException;
import java.util.List;

import org.junit.jupiter.api.Test;
import uk.co.conoregan.themoviedbapi.model.core.MovieResultsPage;
import uk.co.conoregan.themoviedbapi.model.core.TvSeriesResultsPage;
import uk.co.conoregan.themoviedbapi.model.core.multi.Multi;
import uk.co.conoregan.themoviedbapi.model.core.multi.MultiCollection;
import uk.co.conoregan.themoviedbapi.model.core.multi.MultiMovie;
import uk.co.conoregan.themoviedbapi.model.core.multi.MultiPerson;
import uk.co.conoregan.themoviedbapi.model.core.multi.MultiResultsPage;
import uk.co.conoregan.themoviedbapi.model.core.multi.MultiTvSeries;
import uk.co.conoregan.themoviedbapi.model.core.popularperson.PopularPersonResultsPage;
import uk.co.conoregan.themoviedbapi.model.search.CollectionResultsPage;
import uk.co.conoregan.themoviedbapi.model.search.CompanyResultsPage;
import uk.co.conoregan.themoviedbapi.model.search.KeywordResultsPage;
import uk.co.conoregan.themoviedbapi.testutil.TestUtils;
import uk.co.conoregan.themoviedbapi.testutil.ValidatorConfig;
import uk.co.conoregan.themoviedbapi.tools.TmdbException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * Tests for {@link TmdbSearch}.
 */
public class TmdbSearchTest extends AbstractTmdbApiTest<TmdbSearch> {
    @Override
    public TmdbSearch createApiToTest() {
        return getTmdbApi().getSearch();
    }

    /**
     * Tests {@link TmdbSearch#searchCollection(String, String, Boolean, Integer, String)} with an expected result.
     */
    @Test
    public void testSearchCollection() throws IOException, TmdbException {
        requests.expectGet("/3/search/collection?query=batman&language=en-US", "search/collection.json");

        CollectionResultsPage collectionResultsPage = getApiToTest().searchCollection("batman", "en-US", null, null, null);
        assertNotNull(collectionResultsPage);
        TestUtils.validateAbstractJsonMappingFields(collectionResultsPage);
    }

    /**
     * Tests {@link TmdbSearch#searchCompany(String, Integer)} with an expected result.
     */
    @Test
    public void testSearchCompany() throws IOException, TmdbException {
        requests.expectGet("/3/search/company?query=amici+films", "search/company.json");

        CompanyResultsPage companyResultsPage = getApiToTest().searchCompany("amici films", null);
        assertNotNull(companyResultsPage);
        TestUtils.validateAbstractJsonMappingFields(companyResultsPage);
    }

    /**
     * Tests {@link TmdbSearch#searchKeyword(String, Integer)} with an expected result.
     */
    @Test
    public void testSearchKeyword() throws IOException, TmdbException {
        requests.expectGet("/3/search/keyword?query=autograph", "search/keyword.json");

        KeywordResultsPage keywordResultsPage = getApiToTest().searchKeyword("autograph", null);
        assertNotNull(keywordResultsPage);
        TestUtils.validateAbstractJsonMappingFields(keywordResultsPage);
    }

    /**
     * Tests {@link TmdbSearch#searchMovie(String, Boolean, String, String, Integer, String, String)} with an expected result.
     */
    @Test
    public void testSearchMovie() throws IOException, TmdbException {
        requests.expectGet("/3/search/movie?language=en-US&query=batman", "search/movie.json");

        MovieResultsPage movieResultsPage = getApiToTest().searchMovie("batman", null, "en-US", null, null, null, null);
        assertNotNull(movieResultsPage);

        ValidatorConfig validatorConfig = ValidatorConfig.builder()
            .emptyCollectionFieldsToIgnore(List.of("uk.co.conoregan.themoviedbapi.model.core.MovieResultsPage.results.originCountry"))
            .build();
        TestUtils.validateAbstractJsonMappingFields(movieResultsPage, validatorConfig);
    }

    /**
     * Tests {@link TmdbSearch#searchMulti(String, Boolean, String, Integer)} with an expected result.
     */
    @Test
    public void testSearchMulti() throws IOException, TmdbException {
        requests.expectGet("/3/search/multi?query=batman&language=en-US", "search/multi.json");

        MultiResultsPage multiResultsPage = getApiToTest().searchMulti("batman", null, "en-US", null);
        assertNotNull(multiResultsPage);

        ValidatorConfig multiValidatorConfig = ValidatorConfig.builder()
            .emptyCollectionFieldsToIgnore(List.of("uk.co.conoregan.themoviedbapi.model.core.multi.MultiResultsPage.results.originCountry"))
            .build();
        TestUtils.validateAbstractJsonMappingFields(multiResultsPage, multiValidatorConfig);

        List<Multi> results = multiResultsPage.getResults();

        // collection
        Multi multiCollection = results.get(0);
        assertNotNull(multiCollection);
        assertEquals(Multi.MediaType.COLLECTION, multiCollection.getMediaType());
        TestUtils.validateAbstractJsonMappingFields((MultiCollection) multiCollection);

        // movie
        Multi multiMovie = results.get(1);
        assertNotNull(multiMovie);
        assertEquals(Multi.MediaType.MOVIE, multiMovie.getMediaType());

        ValidatorConfig validatorConfig = ValidatorConfig.builder()
            .emptyCollectionFieldsToIgnore(List.of("uk.co.conoregan.themoviedbapi.model.core.multi.MultiMovie.originCountry"))
            .build();
        TestUtils.validateAbstractJsonMappingFields((MultiMovie) multiMovie, validatorConfig);

        // tv
        Multi multiTv = results.get(2);
        assertNotNull(multiTv);
        assertEquals(Multi.MediaType.TV_SERIES, multiTv.getMediaType());
        TestUtils.validateAbstractJsonMappingFields((MultiTvSeries) multiTv);

        // person
        Multi multiPerson = results.get(3);
        assertNotNull(multiPerson);
        assertEquals(Multi.MediaType.PERSON, multiPerson.getMediaType());
        TestUtils.validateAbstractJsonMappingFields((MultiPerson) multiPerson);
    }

    /**
     * Tests {@link TmdbSearch#searchPerson(String, Boolean, String, Integer)} with an expected result.
     */
    @Test
    public void testSearchPerson() throws IOException, TmdbException {
        requests.expectGet("/3/search/person?query=vin&language=en-US", "search/person.json");

        PopularPersonResultsPage personResultsPage = getApiToTest().searchPerson("vin", null, "en-US", null);
        assertNotNull(personResultsPage);
        TestUtils.validateAbstractJsonMappingFields(personResultsPage);
    }

    /**
     * Tests {@link TmdbSearch#searchTv(String, Integer, Boolean, String, Integer, Integer)} with an expected result.
     */
    @Test
    public void testSearchTv() throws IOException, TmdbException {
        requests.expectGet("/3/search/tv?query=batman&language=en-US", "search/tv.json");

        TvSeriesResultsPage tvSeriesResultsPage = getApiToTest().searchTv("batman", null, null, "en-US", null, null);
        assertNotNull(tvSeriesResultsPage);
        TestUtils.validateAbstractJsonMappingFields(tvSeriesResultsPage);
    }
}

package uk.co.conoregan.themoviedbapi;

import java.io.IOException;
import java.util.List;

import org.junit.jupiter.api.Test;
import uk.co.conoregan.themoviedbapi.model.core.MovieResultsPage;
import uk.co.conoregan.themoviedbapi.model.movielists.MovieResultsPageWithDates;
import uk.co.conoregan.themoviedbapi.testutil.TestUtils;
import uk.co.conoregan.themoviedbapi.testutil.ValidatorConfig;
import uk.co.conoregan.themoviedbapi.tools.TmdbException;

import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * Tests for {@link TmdbMovieLists}.
 */
public class TmdbMovieListsTest extends AbstractTmdbApiTest<TmdbMovieLists> {
    @Override
    public TmdbMovieLists createApiToTest() {
        return getTmdbApi().getMovieLists();
    }

    /**
     * Test {@link TmdbMovieLists#getNowPlaying(String, Integer, String)} with an expected result.
     */
    @Test
    public void testGetNowPlaying() throws IOException, TmdbException {
        requests.expectGet("/3/movie/now_playing?language=en-US&page=1", "movie_lists/now_playing.json");

        MovieResultsPageWithDates movieResultsPageWithDates = getApiToTest().getNowPlaying("en-US", 1, null);
        assertNotNull(movieResultsPageWithDates);

        ValidatorConfig validatorConfig = ValidatorConfig.builder()
            .emptyCollectionFieldsToIgnore(List.of(
                "uk.co.conoregan.themoviedbapi.model.movielists.MovieResultsPageWithDates.results.originCountry"
            ))
            .build();
        TestUtils.validateAbstractJsonMappingFields(movieResultsPageWithDates, validatorConfig);
    }

    /**
     * Test {@link TmdbMovieLists#getPopular(String, Integer, String)} with an expected result.
     */
    @Test
    public void testGetPopular() throws IOException, TmdbException {
        requests.expectGet("/3/movie/popular?language=en-US&page=1", "movie_lists/popular.json");

        MovieResultsPage movieResultsPage = getApiToTest().getPopular("en-US", 1, null);
        assertNotNull(movieResultsPage);

        ValidatorConfig validatorConfig = ValidatorConfig.builder()
            .emptyCollectionFieldsToIgnore(List.of("uk.co.conoregan.themoviedbapi.model.core.MovieResultsPage.results.originCountry"))
            .build();
        TestUtils.validateAbstractJsonMappingFields(movieResultsPage, validatorConfig);
    }

    /**
     * Test {@link TmdbMovieLists#getTopRated(String, Integer, String)} with an expected result.
     */
    @Test
    public void testGetTopRated() throws IOException, TmdbException {
        requests.expectGet("/3/movie/top_rated?language=en-US&page=1", "movie_lists/top_rated.json");

        MovieResultsPage movieResultsPage = getApiToTest().getTopRated("en-US", 1, null);
        assertNotNull(movieResultsPage);

        ValidatorConfig validatorConfig = ValidatorConfig.builder()
            .emptyCollectionFieldsToIgnore(List.of("uk.co.conoregan.themoviedbapi.model.core.MovieResultsPage.results.originCountry"))
            .build();
        TestUtils.validateAbstractJsonMappingFields(movieResultsPage, validatorConfig);
    }

    /**
     * Test {@link TmdbMovieLists#getUpcoming(String, Integer, String)} with an expected result.
     */
    @Test
    public void testGetUpcoming() throws IOException, TmdbException {
        requests.expectGet("/3/movie/upcoming?language=en-US&page=1", "movie_lists/upcoming.json");

        MovieResultsPageWithDates movieResultsPageWithDates = getApiToTest().getUpcoming("en-US", 1, null);
        assertNotNull(movieResultsPageWithDates);

        ValidatorConfig validatorConfig = ValidatorConfig.builder()
            .emptyCollectionFieldsToIgnore(List.of(
                "uk.co.conoregan.themoviedbapi.model.movielists.MovieResultsPageWithDates.results.originCountry"
            ))
            .build();
        TestUtils.validateAbstractJsonMappingFields(movieResultsPageWithDates, validatorConfig);
    }
}

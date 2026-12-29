package uk.co.conoregan.themoviedbapi;

import java.io.IOException;

import org.junit.jupiter.api.Test;
import uk.co.conoregan.themoviedbapi.model.core.TvSeriesResultsPage;
import uk.co.conoregan.themoviedbapi.testutil.TestUtils;
import uk.co.conoregan.themoviedbapi.tools.TmdbException;

import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * Tests for {@link TmdbTvSeriesLists}.
 */
public class TmdbTvSeriesListsTest extends AbstractTmdbApiTest<TmdbTvSeriesLists> {
    @Override
    public TmdbTvSeriesLists createApiToTest() {
        return getTmdbApi().getTvSeriesLists();
    }

    /**
     * Tests {@link TmdbTvSeriesLists#getAiringToday(String, Integer, String)} with an expected result.
     */
    @Test
    public void testGetAiringToday() throws IOException, TmdbException {
        requests.expectGet("/3/tv/airing_today?language=en-US", "tv_series_lists/airing_today.json");

        TvSeriesResultsPage tvSeriesResultsPage = getApiToTest().getAiringToday("en-US", null, null);
        assertNotNull(tvSeriesResultsPage);
        TestUtils.validateAbstractJsonMappingFields(tvSeriesResultsPage);
    }

    /**
     * Tests {@link TmdbTvSeriesLists#getOnTheAir(String, Integer, String)} with an expected result.
     */
    @Test
    public void testGetOnTheAir() throws IOException, TmdbException {
        requests.expectGet("/3/tv/on_the_air?language=en-US", "tv_series_lists/on_the_air.json");

        TvSeriesResultsPage tvSeriesResultsPage = getApiToTest().getOnTheAir("en-US", null, null);
        assertNotNull(tvSeriesResultsPage);
        TestUtils.validateAbstractJsonMappingFields(tvSeriesResultsPage);
    }

    /**
     * Tests {@link TmdbTvSeriesLists#getPopular(String, Integer)} with an expected result.
     */
    @Test
    public void testGetPopular() throws IOException, TmdbException {
        requests.expectGet("/3/tv/popular?language=en-US", "tv_series_lists/popular.json");

        TvSeriesResultsPage tvSeriesResultsPage = getApiToTest().getPopular("en-US", null);
        assertNotNull(tvSeriesResultsPage);
        TestUtils.validateAbstractJsonMappingFields(tvSeriesResultsPage);
    }

    /**
     * Tests {@link TmdbTvSeriesLists#getTopRated(String, Integer)} with an expected result.
     */
    @Test
    public void testGetTopRated() throws IOException, TmdbException {
        requests.expectGet("/3/tv/top_rated?language=en-US", "tv_series_lists/top_rated.json");

        TvSeriesResultsPage tvSeriesResultsPage = getApiToTest().getTopRated("en-US", null);
        assertNotNull(tvSeriesResultsPage);
        TestUtils.validateAbstractJsonMappingFields(tvSeriesResultsPage);
    }
}

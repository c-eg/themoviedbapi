package uk.co.conoregan.themoviedbapi;

import java.io.IOException;
import java.util.List;

import org.junit.jupiter.api.Test;
import uk.co.conoregan.themoviedbapi.model.core.MovieResultsPage;
import uk.co.conoregan.themoviedbapi.model.core.TvSeriesResultsPage;
import uk.co.conoregan.themoviedbapi.testutil.TestUtils;
import uk.co.conoregan.themoviedbapi.testutil.ValidatorConfig;
import uk.co.conoregan.themoviedbapi.tools.TmdbException;
import uk.co.conoregan.themoviedbapi.tools.builders.discover.DiscoverMovieParamBuilder;
import uk.co.conoregan.themoviedbapi.tools.builders.discover.DiscoverTvParamBuilder;

import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * Tests for {@link TmdbDiscover}.
 */
public class TmdbDiscoverTest extends AbstractTmdbApiTest<TmdbDiscover> {
    @Override
    public TmdbDiscover createApiToTest() {
        return getTmdbApi().getDiscover();
    }

    /**
     * Test for {@link TmdbDiscover#getMovie(DiscoverMovieParamBuilder)} with an expected result & search params from the builder.
     */
    @Test
    public void testGetMovie() throws IOException, TmdbException {
        requests.expectGet("/3/discover/movie?page=1", "discover/movies.json");

        DiscoverMovieParamBuilder discoverMovieParamBuilder = new DiscoverMovieParamBuilder()
            .page(1);

        MovieResultsPage movieResultsPage = getApiToTest().getMovie(discoverMovieParamBuilder);
        assertNotNull(movieResultsPage);

        ValidatorConfig validatorConfig = ValidatorConfig.builder()
            .emptyCollectionFieldsToIgnore(List.of("uk.co.conoregan.themoviedbapi.model.core.MovieResultsPage.results.originCountry"))
            .build();
        TestUtils.validateAbstractJsonMappingFields(movieResultsPage, validatorConfig);
    }

    /**
     * Test for {@link TmdbDiscover#getMovie(DiscoverMovieParamBuilder)} with an expected result, mull builder.
     */
    @Test
    public void testGetMovieNullBuilder() throws IOException, TmdbException {
        requests.expectGet("/3/discover/movie", "discover/movies.json");

        MovieResultsPage movieResultsPage = getApiToTest().getMovie(null);
        assertNotNull(movieResultsPage);

        ValidatorConfig validatorConfig = ValidatorConfig.builder()
            .emptyCollectionFieldsToIgnore(List.of("uk.co.conoregan.themoviedbapi.model.core.MovieResultsPage.results.originCountry"))
            .build();
        TestUtils.validateAbstractJsonMappingFields(movieResultsPage, validatorConfig);
    }

    /**
     * Test for {@link TmdbDiscover#getTv(DiscoverTvParamBuilder)} with an expected result & search params from the builder.
     */
    @Test
    public void testGetTv() throws IOException, TmdbException {
        requests.expectGet("/3/discover/tv?page=1", "discover/tv.json");

        DiscoverTvParamBuilder discoverTvParamBuilder = new DiscoverTvParamBuilder()
            .page(1);

        TvSeriesResultsPage tvSeriesResultsPage = getApiToTest().getTv(discoverTvParamBuilder);
        assertNotNull(tvSeriesResultsPage);
        TestUtils.validateAbstractJsonMappingFields(tvSeriesResultsPage);
    }

    /**
     * Test for {@link TmdbDiscover#getTv(DiscoverTvParamBuilder)} with an expected result, null builder.
     */
    @Test
    public void testGetTvNullBuilder() throws IOException, TmdbException {
        requests.expectGet("/3/discover/tv", "discover/tv.json");

        TvSeriesResultsPage tvSeriesResultsPage = getApiToTest().getTv(null);
        assertNotNull(tvSeriesResultsPage);
        TestUtils.validateAbstractJsonMappingFields(tvSeriesResultsPage);
    }
}

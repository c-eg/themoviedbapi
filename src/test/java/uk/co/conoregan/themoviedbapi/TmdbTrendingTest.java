package uk.co.conoregan.themoviedbapi;

import java.io.IOException;
import java.util.List;

import org.junit.jupiter.api.Test;
import uk.co.conoregan.themoviedbapi.model.core.MovieResultsPage;
import uk.co.conoregan.themoviedbapi.model.core.TvSeriesResultsPage;
import uk.co.conoregan.themoviedbapi.model.core.multi.MultiResultsPage;
import uk.co.conoregan.themoviedbapi.model.core.popularperson.PopularPersonResultsPage;
import uk.co.conoregan.themoviedbapi.testutil.TestUtils;
import uk.co.conoregan.themoviedbapi.testutil.ValidatorConfig;
import uk.co.conoregan.themoviedbapi.tools.TmdbException;
import uk.co.conoregan.themoviedbapi.tools.model.time.TimeWindow;

import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * Tests for {@link TmdbTrending}.
 */
public class TmdbTrendingTest extends AbstractTmdbApiTest<TmdbTrending> {
    @Override
    public TmdbTrending createApiToTest() {
        return getTmdbApi().getTrending();
    }

    /**
     * Tests {@link TmdbTrending#getAll(TimeWindow, String)} with an expected result.
     */
    @Test
    public void testGetAll() throws IOException, TmdbException {
        requests.expectGet("/3/trending/all/week?language=en-US&page=1", "trending/all.json");

        MultiResultsPage allResults = getApiToTest().getAll(TimeWindow.WEEK, "en-US");
        assertNotNull(allResults);

        ValidatorConfig validatorConfig = ValidatorConfig.builder()
            .emptyCollectionFieldsToIgnore(List.of(
                "uk.co.conoregan.themoviedbapi.model.core.multi.MultiResultsPage.results.originCountry"
            ))
            .build();
        TestUtils.validateAbstractJsonMappingFields(allResults, validatorConfig);
    }

    /**
     * Tests {@link TmdbTrending#getMovies(TimeWindow, String)} with an expected result.
     */
    @Test
    public void testGetMovies() throws IOException, TmdbException {
        requests.expectGet("/3/trending/movie/week?language=en-US&page=1", "trending/movies.json");

        MovieResultsPage movieResults = getApiToTest().getMovies(TimeWindow.WEEK, "en-US");
        assertNotNull(movieResults);

        ValidatorConfig validatorConfig = ValidatorConfig.builder()
            .emptyCollectionFieldsToIgnore(List.of("uk.co.conoregan.themoviedbapi.model.core.MovieResultsPage.results.originCountry"))
            .build();
        TestUtils.validateAbstractJsonMappingFields(movieResults, validatorConfig);
    }

    /**
     * Tests {@link TmdbTrending#getPeople(TimeWindow, String)} with an expected result.
     */
    @Test
    public void testGetPeople() throws IOException, TmdbException {
        requests.expectGet("/3/trending/person/week?language=en-US&page=1", "trending/people.json");

        PopularPersonResultsPage peopleResults = getApiToTest().getPeople(TimeWindow.WEEK, "en-US");
        assertNotNull(peopleResults);
        TestUtils.validateAbstractJsonMappingFields(peopleResults);
    }

    /**
     * Tests {@link TmdbTrending#getTv(TimeWindow, String)} with an expected result.
     */
    @Test
    public void testGetTv() throws IOException, TmdbException {
        requests.expectGet("/3/trending/tv/week?language=en-US&page=1", "trending/tv.json");

        TvSeriesResultsPage tvResults = getApiToTest().getTv(TimeWindow.WEEK, "en-US");
        assertNotNull(tvResults);
        TestUtils.validateAbstractJsonMappingFields(tvResults);
    }
}

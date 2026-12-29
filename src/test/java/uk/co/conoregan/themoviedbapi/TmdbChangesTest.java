package uk.co.conoregan.themoviedbapi;

import java.io.IOException;

import org.junit.jupiter.api.Test;
import uk.co.conoregan.themoviedbapi.model.changes.ChangesResultsPage;
import uk.co.conoregan.themoviedbapi.testutil.TestUtils;
import uk.co.conoregan.themoviedbapi.tools.TmdbException;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Tests for {@link TmdbChanges}.
 */
public class TmdbChangesTest extends AbstractTmdbApiTest<TmdbChanges> {
    @Override
    public TmdbChanges createApiToTest() {
        return getTmdbApi().getChanges();
    }

    /**
     * Tests the {@link TmdbChanges#getMovieChangesList(String, String, Integer)} with an expected result.
     */
    @Test
    public void testGetMovieChangesList() throws TmdbException, IOException {
        String startDate = "2023-01-13";
        String endDate = "2023-01-14";
        int page = 1;

        requests.expectGet("/3/movie/changes?start_date=2023-01-13&end_date=2023-01-14&page=1", "changes/movie_list.json");

        ChangesResultsPage changesResultsPage = getApiToTest().getMovieChangesList(startDate, endDate, page);
        assertNotNull(changesResultsPage);
        TestUtils.validateAbstractJsonMappingFields(changesResultsPage);
    }

    /**
     * Tests the {@link TmdbChanges#getPeopleChangesList(String, String, Integer)} with an expected result.
     */
    @Test
    public void testGetPeopleChangesList() throws TmdbException, IOException {
        String startDate = "2023-01-13";
        String endDate = "2023-01-14";
        int page = 1;

        requests.expectGet("/3/person/changes?start_date=2023-01-13&end_date=2023-01-14&page=1", "changes/people_list.json");

        ChangesResultsPage changesResultsPage = getApiToTest().getPeopleChangesList(startDate, endDate, page);
        assertNotNull(changesResultsPage);
        TestUtils.validateAbstractJsonMappingFields(changesResultsPage);
    }

    /**
     * Tests the {@link TmdbChanges#getTvChangesList(String, String, Integer)} with an expected result.
     */
    @Test
    public void testGetTvChangesList() throws TmdbException, IOException {
        String startDate = "2023-01-13";
        String endDate = "2023-01-14";
        int page = 1;

        requests.expectGet("/3/tv/changes?start_date=2023-01-13&end_date=2023-01-14&page=1", "changes/tv_list.json");

        ChangesResultsPage changesResultsPage = getApiToTest().getTvChangesList(startDate, endDate, page);
        assertNotNull(changesResultsPage);
        TestUtils.validateAbstractJsonMappingFields(changesResultsPage);
    }

    @Test
    public void getMovieChangesList_dateRangeTooLong() {
        assertThrows(IllegalArgumentException.class, () -> getApiToTest().getMovieChangesList("2023-01-01", "2023-01-16", null));
    }

    @Test
    public void getPeopleChangesList_dateRangeTooLong() {
        assertThrows(IllegalArgumentException.class, () -> getApiToTest().getPeopleChangesList("2023-01-01", "2023-01-16", null));
    }

    @Test
    public void getTvChangesList_dateRangeTooLong() {
        assertThrows(IllegalArgumentException.class, () -> getApiToTest().getTvChangesList("2023-01-01", "2023-01-16", null));
    }
}

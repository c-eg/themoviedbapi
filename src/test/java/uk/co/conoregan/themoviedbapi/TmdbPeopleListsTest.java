package uk.co.conoregan.themoviedbapi;

import java.io.IOException;

import org.junit.jupiter.api.Test;
import uk.co.conoregan.themoviedbapi.model.core.popularperson.PopularPersonResultsPage;
import uk.co.conoregan.themoviedbapi.testutil.TestUtils;
import uk.co.conoregan.themoviedbapi.tools.TmdbException;

import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * Tests for {@link TmdbPeopleLists}.
 */
public class TmdbPeopleListsTest extends AbstractTmdbApiTest<TmdbPeopleLists> {
    @Override
    public TmdbPeopleLists createApiToTest() {
        return getTmdbApi().getPeopleLists();
    }

    /**
     * Test {@link TmdbPeopleLists#getPopular(String, Integer)} with an expected result.
     */
    @Test
    public void testGetPopular() throws IOException, TmdbException {
        requests.expectGet("/3/person/popular?language=en-US&page=1", "people_lists/popular.json");

        PopularPersonResultsPage popularPersonResultsPage = getApiToTest().getPopular("en-US", 1);
        assertNotNull(popularPersonResultsPage);
        TestUtils.validateAbstractJsonMappingFields(popularPersonResultsPage);
    }
}

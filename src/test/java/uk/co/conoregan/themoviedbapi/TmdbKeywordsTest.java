package uk.co.conoregan.themoviedbapi;

import java.io.IOException;

import org.junit.jupiter.api.Test;
import uk.co.conoregan.themoviedbapi.model.keywords.Keyword;
import uk.co.conoregan.themoviedbapi.testutil.TestUtils;
import uk.co.conoregan.themoviedbapi.tools.TmdbException;

import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * Tests for {@link TmdbKeywords}.
 */
public class TmdbKeywordsTest extends AbstractTmdbApiTest<TmdbKeywords> {
    @Override
    public TmdbKeywords createApiToTest() {
        return getTmdbApi().getKeywords();
    }

    /**
     * Tests {@link TmdbKeywords#getDetails(int)} with an expected result.
     */
    @Test
    public void testGetDetails() throws TmdbException, IOException {
        requests.expectGet("/3/keyword/1", "keywords/details.json");

        Keyword keyword = getApiToTest().getDetails(1);
        assertNotNull(keyword);
        TestUtils.validateAbstractJsonMappingFields(keyword);
    }
}

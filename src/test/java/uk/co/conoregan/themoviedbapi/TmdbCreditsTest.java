package uk.co.conoregan.themoviedbapi;

import java.io.IOException;

import org.junit.jupiter.api.Test;
import uk.co.conoregan.themoviedbapi.model.credits.Credit;
import uk.co.conoregan.themoviedbapi.model.credits.CreditType;
import uk.co.conoregan.themoviedbapi.model.credits.MediaType;
import uk.co.conoregan.themoviedbapi.testutil.TestUtils;
import uk.co.conoregan.themoviedbapi.tools.TmdbException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * Tests {@link TmdbCredits}.
 */
public class TmdbCreditsTest extends AbstractTmdbApiTest<TmdbCredits> {
    @Override
    public TmdbCredits createApiToTest() {
        return getTmdbApi().getCredits();
    }

    /**
     * Tests the method {@link TmdbCredits#getDetails(String, String)} with an expected result, for a tv credit.
     */
    @Test
    public void testGetDetailsTv() throws IOException, TmdbException {
        String creditId = "6024a814c0ae36003d59cc3c";

        requests.expectGet("/3/credit/" + creditId + "?language=en-US", "credits/details_tv.json");

        Credit credit = getApiToTest().getDetails(creditId, "en-US");
        assertNotNull(credit);

        assertEquals(CreditType.CAST, credit.getCreditType());
        assertEquals(MediaType.TV, credit.getMediaType());

        TestUtils.validateAbstractJsonMappingFields(credit);
    }

    /**
     * Tests the method {@link TmdbCredits#getDetails(String, String)} with an expected result, for a movie credit.
     */
    @Test
    public void testGetDetailsMovie() throws IOException, TmdbException {
        String creditId = "630cbd43ede1b00083c3badf";

        requests.expectGet("/3/credit/" + creditId + "?language=en-US", "credits/details_movie.json");

        Credit credit = getApiToTest().getDetails(creditId, "en-US");
        assertNotNull(credit);

        assertEquals(MediaType.MOVIE, credit.getMediaType());
        TestUtils.validateAbstractJsonMappingFields(credit);
    }
}

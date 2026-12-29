package uk.co.conoregan.themoviedbapi;

import java.io.IOException;

import org.junit.jupiter.api.Test;
import uk.co.conoregan.themoviedbapi.model.reviews.Review;
import uk.co.conoregan.themoviedbapi.testutil.TestUtils;
import uk.co.conoregan.themoviedbapi.tools.RequestType;
import uk.co.conoregan.themoviedbapi.tools.TmdbException;
import uk.co.conoregan.themoviedbapi.tools.TmdbRequest;
import uk.co.conoregan.themoviedbapi.tools.TmdbResponse;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.when;

/**
 * Tests {@link TmdbReviews}.
 */
public class TmdbReviewsTest extends AbstractTmdbApiTest<TmdbReviews> {
    @Override
    public TmdbReviews createApiToTest() {
        return getTmdbApi().getReviews();
    }

    /**
     * Test {@link TmdbReviews#getDetails(String)} with an expected result.
     */
    @Test
    public void testGetDetails() throws IOException, TmdbException {
        String reviewId = "640b2aeecaaca20079decdcc";

        String body = TestUtils.readTestFile("api_responses/reviews/details.json");
        String url = "https://api.themoviedb.org/3/review/" + reviewId;
        when(getRequestExecutor().execute(new TmdbRequest(url, RequestType.GET))).thenReturn(new TmdbResponse(200, body));

        Review review = getApiToTest().getDetails(reviewId);
        assertNotNull(review);
        assertEquals(reviewId, review.getId());
        TestUtils.validateAbstractJsonMappingFields(review);
    }
}

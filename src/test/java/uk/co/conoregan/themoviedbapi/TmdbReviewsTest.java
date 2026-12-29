package uk.co.conoregan.themoviedbapi;

import java.io.IOException;

import org.junit.jupiter.api.Test;
import uk.co.conoregan.themoviedbapi.model.reviews.Review;
import uk.co.conoregan.themoviedbapi.testutil.TestUtils;
import uk.co.conoregan.themoviedbapi.tools.TmdbException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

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

        requests.expectGet("/3/review/" + reviewId, "reviews/details.json");

        Review review = getApiToTest().getDetails(reviewId);
        assertNotNull(review);
        assertEquals(reviewId, review.getId());
        TestUtils.validateAbstractJsonMappingFields(review);
    }
}

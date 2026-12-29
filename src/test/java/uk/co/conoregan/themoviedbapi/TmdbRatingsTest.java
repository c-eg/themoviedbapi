package uk.co.conoregan.themoviedbapi;

import java.util.stream.Stream;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;
import uk.co.conoregan.themoviedbapi.tools.RequestType;
import uk.co.conoregan.themoviedbapi.tools.TmdbException;
import uk.co.conoregan.themoviedbapi.tools.TmdbRequest;
import uk.co.conoregan.themoviedbapi.tools.TmdbRequestExecutor;
import uk.co.conoregan.themoviedbapi.tools.TmdbResponse;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;
import static uk.co.conoregan.themoviedbapi.tools.ApiUrl.TMDB_API_BASE_URL;

/**
 * Request contracts shared by movie, TV series and TV episode ratings.
 */
class TmdbRatingsTest {
    private final TmdbRequestExecutor executor = mock(TmdbRequestExecutor.class);
    private final TmdbApi api = new TmdbApi(executor);

    private static Stream<Arguments> sessions() {
        return Stream.of(
            Arguments.of("guest-1", null, "?guest_session_id=guest-1"),
            Arguments.of(null, "member-2", "?session_id=member-2"),
            Arguments.of("guest-1", "member-2", "?session_id=member-2&guest_session_id=guest-1"),
            Arguments.of(null, null, "")
        );
    }

    @ParameterizedTest
    @MethodSource("sessions")
    void testAddRating(String guestSessionId, String sessionId, String query) throws TmdbException {
        verifyAddRating(guestSessionId, sessionId, query, 7.5);
    }

    /**
     * Zero is accepted by all three APIs despite the exclusive lower bound in their Javadoc.
     */
    @ParameterizedTest
    @ValueSource(doubles = {0, 10})
    void testRatingBoundariesAccepted(double rating) throws TmdbException {
        verifyAddRating(null, null, "", rating);
    }

    @ParameterizedTest
    @MethodSource("sessions")
    void testDeleteRating(String guestSessionId, String sessionId, String query) throws TmdbException {
        when(executor.execute(any())).thenReturn(new TmdbResponse(200, "{\"status_code\":13}"));

        api.getMovies().deleteRating(123, guestSessionId, sessionId);
        api.getTvSeries().deleteRating(456, guestSessionId, sessionId);
        api.getTvEpisodes().deleteRating(789, 2, 3, guestSessionId, sessionId);

        verifyRatingRequests(query, RequestType.DELETE, null);
    }

    @ParameterizedTest
    @ValueSource(doubles = {-0.1, 10.1})
    void testOutOfRangeRatingRejectedBeforeExecution(double rating) {
        assertThrows(IllegalArgumentException.class, () -> api.getMovies().addRating(123, null, null, rating));
        assertThrows(IllegalArgumentException.class, () -> api.getTvSeries().addRating(456, null, null, rating));
        assertThrows(IllegalArgumentException.class, () -> api.getTvEpisodes().addRating(789, 2, 3, null, null, rating));
        verifyNoInteractions(executor);
    }

    private void verifyAddRating(String guestSessionId, String sessionId, String query, double rating) throws TmdbException {
        when(executor.execute(any())).thenReturn(new TmdbResponse(200, "{\"status_code\":1}"));

        api.getMovies().addRating(123, guestSessionId, sessionId, rating);
        api.getTvSeries().addRating(456, guestSessionId, sessionId, rating);
        api.getTvEpisodes().addRating(789, 2, 3, guestSessionId, sessionId, rating);

        verifyRatingRequests(query, RequestType.POST, "{\"value\":" + rating + "}");
    }

    private void verifyRatingRequests(String query, RequestType type, String body) throws TmdbException {
        verify(executor).execute(new TmdbRequest(TMDB_API_BASE_URL + "movie/123/rating" + query, type, body));
        verify(executor).execute(new TmdbRequest(TMDB_API_BASE_URL + "tv/456/rating" + query, type, body));
        verify(executor).execute(new TmdbRequest(TMDB_API_BASE_URL + "tv/789/season/2/episode/3/rating" + query, type, body));
    }
}

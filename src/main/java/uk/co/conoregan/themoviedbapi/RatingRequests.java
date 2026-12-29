package uk.co.conoregan.themoviedbapi;

import java.util.Map;

import uk.co.conoregan.themoviedbapi.model.core.responses.ResponseStatus;
import uk.co.conoregan.themoviedbapi.tools.ApiUrl;
import uk.co.conoregan.themoviedbapi.tools.RequestType;
import uk.co.conoregan.themoviedbapi.tools.TmdbApiClient;
import uk.co.conoregan.themoviedbapi.tools.TmdbException;
import uk.co.conoregan.themoviedbapi.util.JsonUtil;

/**
 * Sends ratings to the URL supplied by the movie, TV series or TV episode API.
 */
final class RatingRequests {
    private RatingRequests() {
    }

    static ResponseStatus add(TmdbApiClient client, ApiUrl url, String guestSessionId, String sessionId, double rating)
        throws TmdbException {
        if (rating < 0 || rating > 10) {
            throw new IllegalArgumentException("Rating must be: 0 < rating <= 10");
        }

        ApiUrl ratingUrl = withSession(url, guestSessionId, sessionId);
        String body = JsonUtil.toJson(Map.of("value", rating));
        return client.request(ratingUrl, body, RequestType.POST, ResponseStatus.class);
    }

    static ResponseStatus delete(TmdbApiClient client, ApiUrl url, String guestSessionId, String sessionId) throws TmdbException {
        ApiUrl ratingUrl = withSession(url, guestSessionId, sessionId);
        return client.request(ratingUrl, null, RequestType.DELETE, ResponseStatus.class);
    }

    private static ApiUrl withSession(ApiUrl url, String guestSessionId, String sessionId) {
        return url.addQueryParam("session_id", sessionId)
            .addQueryParam("guest_session_id", guestSessionId);
    }
}

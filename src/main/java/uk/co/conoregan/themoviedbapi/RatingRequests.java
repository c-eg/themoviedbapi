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
    private final TmdbApiClient client;
    private final String guestSessionId;
    private final String sessionId;

    RatingRequests(TmdbApiClient client, String guestSessionId, String sessionId) {
        this.client = client;
        this.guestSessionId = guestSessionId;
        this.sessionId = sessionId;
    }

    ResponseStatus add(ApiUrl url, double rating) throws TmdbException {
        if (rating < 0 || rating > 10) {
            throw new IllegalArgumentException("Rating must be: 0 < rating <= 10");
        }

        addSessionParams(url);
        String body = JsonUtil.toJson(Map.of("value", rating));
        return client.request(url, body, RequestType.POST, ResponseStatus.class);
    }

    ResponseStatus delete(ApiUrl url) throws TmdbException {
        addSessionParams(url);
        return client.request(url, null, RequestType.DELETE, ResponseStatus.class);
    }

    private void addSessionParams(ApiUrl url) {
        url.addQueryParam("session_id", sessionId)
            .addQueryParam("guest_session_id", guestSessionId);
    }
}

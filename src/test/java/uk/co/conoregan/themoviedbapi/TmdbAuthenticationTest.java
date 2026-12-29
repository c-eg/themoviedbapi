package uk.co.conoregan.themoviedbapi;

import java.io.IOException;
import java.util.Map;

import org.junit.jupiter.api.Test;
import uk.co.conoregan.themoviedbapi.model.authentication.GuestSession;
import uk.co.conoregan.themoviedbapi.model.authentication.RequestToken;
import uk.co.conoregan.themoviedbapi.model.authentication.Session;
import uk.co.conoregan.themoviedbapi.model.core.responses.ResponseStatusAuthentication;
import uk.co.conoregan.themoviedbapi.model.core.responses.ResponseStatusDelete;
import uk.co.conoregan.themoviedbapi.model.core.responses.TmdbResponseException;
import uk.co.conoregan.themoviedbapi.testutil.TestUtils;
import uk.co.conoregan.themoviedbapi.tools.RequestType;
import uk.co.conoregan.themoviedbapi.tools.TmdbException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertThrowsExactly;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static uk.co.conoregan.themoviedbapi.tools.TmdbResponseCode.INVALID_API_KEY;

/**
 * Tests for {@link TmdbAuthentication}.
 */
public class TmdbAuthenticationTest extends AbstractTmdbApiTest<TmdbAuthentication> {
    @Override
    public TmdbAuthentication createApiToTest() {
        return getTmdbApi().getAuthentication();
    }

    /**
     * Tests {@link TmdbAuthentication#createGuestSession()} with an expected result.
     */
    @Test
    public void testCreateGuestSession() throws TmdbException, IOException {
        requests.expectGet("/3/authentication/guest_session/new", "authentication/create_guest_session.json");

        GuestSession guestSession = getApiToTest().createGuestSession();
        assertNotNull(guestSession);
        TestUtils.validateAbstractJsonMappingFields(guestSession);
    }

    /**
     * Tests {@link TmdbAuthentication#createRequestToken()} with an expected result.
     */
    @Test
    public void testCreateRequestToken() throws TmdbException, IOException {
        requests.expectGet("/3/authentication/token/new", "authentication/create_request_token.json");

        RequestToken requestToken = getApiToTest().createRequestToken();
        assertNotNull(requestToken);
        TestUtils.validateAbstractJsonMappingFields(requestToken);
    }

    /**
     * Tests {@link TmdbAuthentication#getTmdbAuthenticationUrlForRequestToken(RequestToken, String)} with an expected result.
     */
    @Test
    public void testGetTmdbAuthenticationUrlForRequestToken() throws TmdbException, IOException {
        requests.expectGet("/3/authentication/token/new", "authentication/create_request_token.json");

        RequestToken requestToken = getApiToTest().createRequestToken();
        String authUrl = TmdbAuthentication.getTmdbAuthenticationUrlForRequestToken(requestToken, "redirectUrl");
        assertEquals("https://www.themoviedb.org/authenticate/ff5c7eeb5a8870efe3cd7fc5c282cffd26800ecd?redirect_to=redirectUrl", authUrl);
    }

    /**
     * Tests {@link TmdbAuthentication#getTmdbAuthenticationUrlForRequestToken(RequestToken, String)} with a request token that is not
     * successful.
     */
    @Test
    public void testGetTmdbAuthenticationUrlForRequestTokenUnccessfulRequestToken() throws TmdbException, IOException {
        requests.expectGet("/3/authentication/token/new", "authentication/create_request_token.json");

        RequestToken requestToken = getApiToTest().createRequestToken();
        requestToken.setSuccess(false);

        assertThrows(TmdbException.class, () ->
            TmdbAuthentication.getTmdbAuthenticationUrlForRequestToken(requestToken, "redirectUrl"));
    }

    /**
     * Tests {@link TmdbAuthentication#createSession(RequestToken)} with an expected result.
     */
    @Test
    public void testCreateSession() throws TmdbException, IOException {
        String requestTokenStr = "requestToken";

        requests.expect(RequestType.POST, "/3/authentication/session/new",
            Map.of("request_token", "requestToken"), "authentication/create_session.json");

        RequestToken requestToken = new RequestToken();
        requestToken.setSuccess(true);
        requestToken.setRequestToken(requestTokenStr);
        Session session = getApiToTest().createSession(requestToken);
        assertNotNull(session);
        TestUtils.validateAbstractJsonMappingFields(session);
    }

    /**
     * Tests {@link TmdbAuthentication#createSession(RequestToken)} with a request token that is not successful.
     */
    @Test
    public void testCreateSessionUnsuccessfulRequestToken() {
        RequestToken requestToken = new RequestToken();
        requestToken.setSuccess(false);
        assertThrows(TmdbException.class, () -> getApiToTest().createSession(requestToken));
    }

    /**
     * Tests {@link TmdbAuthentication#createAuthenticatedRequestToken(RequestToken, String, String)} with an expected result.
     */
    @Test
    public void testCreateAuthenticatedRequestToken() throws TmdbException, IOException {
        RequestToken requestToken = new RequestToken();
        requestToken.setSuccess(true);
        requestToken.setRequestToken("requestToken");

        requests.expect(RequestType.POST, "/3/authentication/token/validate_with_login",
            Map.of("username", "username", "password", "password", "request_token", "requestToken"),
            "authentication/create_session_with_login.json");

        RequestToken authenticatedRequestToken = getApiToTest().createAuthenticatedRequestToken(requestToken, "username", "password");
        assertNotNull(authenticatedRequestToken);
        TestUtils.validateAbstractJsonMappingFields(authenticatedRequestToken);
    }

    /**
     * Tests {@link TmdbAuthentication#createAuthenticatedRequestToken(RequestToken, String, String)} with a request token that is not
     * successful.
     */
    @Test
    public void testCreateSessionWithLoginUnsuccessfulRequestToken() {
        RequestToken requestToken = new RequestToken();
        requestToken.setSuccess(false);
        assertThrows(TmdbException.class, () ->
            getApiToTest().createAuthenticatedRequestToken(requestToken, "username", "password"));
    }

    /**
     * Tests {@link TmdbAuthentication#deleteSession(String)} with an expected result.
     */
    @Test
    public void testDeleteSession() throws TmdbException, IOException {
        requests.expect(RequestType.DELETE, "/3/authentication/session",
            Map.of("session_id", "sessionId"), "authentication/delete_session.json");

        ResponseStatusDelete responseStatusDelete = getApiToTest().deleteSession("sessionId");
        assertNotNull(responseStatusDelete);
        TestUtils.validateAbstractJsonMappingFields(responseStatusDelete);

        assertTrue(responseStatusDelete.getSuccess());
    }

    /**
     * Tests {@link TmdbAuthentication#deleteSession(String)} with a null session_id.
     */
    @Test
    public void testDeleteSessionNullSession() {
        assertThrows(TmdbException.class, () -> getApiToTest().deleteSession(null));
    }

    /**
     * Tests {@link TmdbAuthentication#validateKey()} with an expected result.
     */
    @Test
    public void testValidateKey() throws TmdbException, IOException {
        requests.expectGet("/3/authentication", "authentication/validate_key.json");

        ResponseStatusAuthentication responseStatusAuthentication = getApiToTest().validateKey();
        assertNotNull(responseStatusAuthentication);
        TestUtils.validateAbstractJsonMappingFields(responseStatusAuthentication);

        assertTrue(responseStatusAuthentication.getSuccess());
    }

    /**
     * Tests {@link TmdbAuthentication#validateKey()} with an unsuccessful result.
     */
    @Test
    public void testValidateKeyUnsuccessful() throws IOException {
        requests.expect(RequestType.GET, "/3/authentication", null, 401, "authentication/validate_key_unsuccessful.json");

        TmdbResponseException exception = assertThrowsExactly(TmdbResponseException.class, getApiToTest()::validateKey);
        assertEquals(INVALID_API_KEY, exception.getResponseCode());
    }
}

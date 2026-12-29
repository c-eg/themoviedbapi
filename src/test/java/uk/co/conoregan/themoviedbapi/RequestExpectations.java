package uk.co.conoregan.themoviedbapi;

import java.io.IOException;
import java.util.Arrays;
import java.util.Map;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.json.JsonMapper;
import uk.co.conoregan.themoviedbapi.testutil.TestUtils;
import uk.co.conoregan.themoviedbapi.tools.RequestType;
import uk.co.conoregan.themoviedbapi.tools.TmdbRequest;
import uk.co.conoregan.themoviedbapi.tools.TmdbRequestExecutor;
import uk.co.conoregan.themoviedbapi.tools.TmdbResponse;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.fail;

/**
 * Checks the request sent by an endpoint before returning its response fixture.
 */
final class RequestExpectations implements TmdbRequestExecutor {
    private static final JsonMapper JSON = JsonMapper.builder()
        .enable(DeserializationFeature.FAIL_ON_READING_DUP_TREE_KEY, DeserializationFeature.FAIL_ON_TRAILING_TOKENS)
        .build();

    private Expectation pending;

    void expectGet(String target, String fixture) throws IOException {
        expect(RequestType.GET, target, null, fixture);
    }

    void expect(RequestType method, String target, Map<String, ?> body, String fixture) throws IOException {
        expect(method, target, body, 200, fixture);
    }

    void expect(RequestType method, String target, Map<String, ?> body, int status, String fixture) throws IOException {
        verify();
        String response = TestUtils.readTestFile("api_responses/" + fixture);
        pending = new Expectation(method, target, body, new TmdbResponse(status, response));
    }

    @Override
    public TmdbResponse execute(TmdbRequest request) {
        assertNotNull(pending, () -> "Unexpected request " + request.requestType() + " " + request.url());
        Expectation expected = pending;
        pending = null;

        assertEquals(expected.method(), request.requestType(), "HTTP method");
        assertEquals(sortedQuery("https://api.themoviedb.org" + expected.target()), sortedQuery(request.url()), "Request URL");
        if (expected.body() == null) {
            assertNull(request.jsonBody(), "Unexpected request body");
        }
        else {
            assertNotNull(request.jsonBody(), "Missing request body");
            JsonNode actual = assertDoesNotThrow(() -> JSON.readTree(request.jsonBody()), "Invalid request body");
            assertEquals(JSON.valueToTree(expected.body()), actual, "Request body");
        }
        return expected.response();
    }

    void verify() {
        if (pending != null) {
            fail("Missing request " + pending.method() + " " + pending.target());
        }
    }

    private static String sortedQuery(String url) {
        int start = url.indexOf('?') + 1;
        if (start == 0) {
            return url;
        }

        // Keep raw escaping, repeated parameters and empty segments significant.
        String[] parameters = url.substring(start).split("&", -1);
        Arrays.sort(parameters);
        return url.substring(0, start) + String.join("&", parameters);
    }

    private record Expectation(RequestType method, String target, Map<String, ?> body, TmdbResponse response) {
    }
}

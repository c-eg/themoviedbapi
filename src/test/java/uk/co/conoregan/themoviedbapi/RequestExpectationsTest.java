package uk.co.conoregan.themoviedbapi;

import java.io.IOException;
import java.util.Map;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullSource;
import org.junit.jupiter.params.provider.ValueSource;
import uk.co.conoregan.themoviedbapi.tools.TmdbRequest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static uk.co.conoregan.themoviedbapi.tools.RequestType.GET;
import static uk.co.conoregan.themoviedbapi.tools.RequestType.POST;

/**
 * Tests for the endpoint fixture executor.
 */
class RequestExpectationsTest {
    private final RequestExpectations requests = new RequestExpectations();

    @ParameterizedTest
    @ValueSource(strings = {
        "query=a%26b", "query=a%26b&page=1&extra=true", "query=a%26b&page=1&page=1",
        "query=a&b&page=1", "query=a%2526b&page=1", "query=a%26b&page=1&"
    })
    void rejectsMissingExtraOrIncorrectlyEscapedParameters(String query) throws IOException {
        requests.expectGet("/3/search/company?query=a%26b&page=1", "search/company.json");

        TmdbRequest request = new TmdbRequest("https://api.themoviedb.org/3/search/company?" + query, GET);
        assertThrows(AssertionError.class, () -> requests.execute(request));
    }

    @Test
    void rejectsUnexpectedBodyEvenForPost() throws IOException {
        requests.expect(POST, "/3/list/123/clear", null, "lists/clear.json");

        TmdbRequest request = new TmdbRequest("https://api.themoviedb.org/3/list/123/clear", POST, "{}");
        assertThrows(AssertionError.class, () -> requests.execute(request));
    }

    @Test
    void acceptsEquivalentJsonObjects() throws IOException {
        requests.expect(POST, "/3/list", Map.of("name", "test", "language", "en"), "lists/create.json");

        TmdbRequest request = new TmdbRequest("https://api.themoviedb.org/3/list", POST, "{ \"language\": \"en\", \"name\": \"test\" }");
        assertEquals(200, requests.execute(request).statusCode());
    }

    @ParameterizedTest
    @NullSource
    @ValueSource(strings = {
        "{}", "{\"media_id\":\"456\"}", "{\"media_id\":456,\"extra\":true}",
        "{\"media_id\":123,\"media_id\":456}", "{\"media_id\":456} {}"
    })
    void rejectsMissingOrIncorrectJsonBodies(String body) throws IOException {
        requests.expect(POST, "/3/list/123/add_item", Map.of("media_id", 456), "lists/add_movie.json");

        TmdbRequest request = new TmdbRequest("https://api.themoviedb.org/3/list/123/add_item", POST, body);
        assertThrows(AssertionError.class, () -> requests.execute(request));
    }
}

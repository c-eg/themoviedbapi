package uk.co.conoregan.themoviedbapi;

import lombok.Getter;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;

/**
 * Abstract test class for TMDB API tests.
 *
 * @param <T> the type of TMDB API to test.
 */
public abstract class AbstractTmdbApiTest<T> {
    final RequestExpectations requests = new RequestExpectations();

    @Getter
    private TmdbApi tmdbApi;

    @Getter
    private T apiToTest;

    /**
     * Sets up the endpoint with the fixture executor.
     */
    @BeforeEach
    public void setUp() {
        tmdbApi = new TmdbApi(requests);
        apiToTest = createApiToTest();
    }

    @AfterEach
    void verifyRequests() {
        requests.verify();
    }

    /**
     * Creates an instance of the API to test.
     *
     * @return an instance of the API to test
     */
    public abstract T createApiToTest();
}

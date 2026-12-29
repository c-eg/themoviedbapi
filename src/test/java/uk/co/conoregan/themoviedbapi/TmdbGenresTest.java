package uk.co.conoregan.themoviedbapi;

import java.io.IOException;
import java.util.List;

import org.junit.jupiter.api.Test;
import uk.co.conoregan.themoviedbapi.model.core.Genre;
import uk.co.conoregan.themoviedbapi.testutil.TestUtils;
import uk.co.conoregan.themoviedbapi.tools.TmdbException;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * Tests for {@link TmdbGenre}.
 */
public class TmdbGenresTest extends AbstractTmdbApiTest<TmdbGenre> {
    @Override
    public TmdbGenre createApiToTest() {
        return getTmdbApi().getGenre();
    }

    /**
     * Tests {@link TmdbGenre#getMovieList(String)} with an expected result.
     */
    @Test
    public void testGetMovieList() throws IOException, TmdbException {
        requests.expectGet("/3/genre/movie/list?language=en", "genres/movie_list.json");

        List<Genre> genres = getApiToTest().getMovieList("en");
        assertNotNull(genres);
        assertFalse(genres.isEmpty());

        Genre genre = genres.get(0);
        assertNotNull(genre);
        TestUtils.validateAbstractJsonMappingFields(genre);
    }

    /**
     * Tests {@link TmdbGenre#getTvList(String)} with an expected result.
     */
    @Test
    public void testGetTvList() throws IOException, TmdbException {
        requests.expectGet("/3/genre/tv/list?language=en", "genres/tv_list.json");

        List<Genre> genres = getApiToTest().getTvList("en");
        assertNotNull(genres);
        assertFalse(genres.isEmpty());

        Genre genre = genres.get(0);
        assertNotNull(genre);
        TestUtils.validateAbstractJsonMappingFields(genre);
    }
}

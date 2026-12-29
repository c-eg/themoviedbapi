package uk.co.conoregan.themoviedbapi;

import java.io.IOException;
import java.util.List;

import org.junit.jupiter.api.Test;
import uk.co.conoregan.themoviedbapi.model.find.FindResults;
import uk.co.conoregan.themoviedbapi.testutil.TestUtils;
import uk.co.conoregan.themoviedbapi.testutil.ValidatorConfig;
import uk.co.conoregan.themoviedbapi.tools.TmdbException;
import uk.co.conoregan.themoviedbapi.tools.model.time.ExternalSource;

import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * Tests for {@link TmdbFind}.
 */
public class TmdbFindTest extends AbstractTmdbApiTest<TmdbFind> {
    @Override
    public TmdbFind createApiToTest() {
        return getTmdbApi().getFind();
    }

    /**
     * Test for {@link TmdbFind#findById(String, ExternalSource, String)} with movie results.
     */
    @Test
    public void testFindByIdMovieResults() throws IOException, TmdbException {
        requests.expectGet("/3/find/nm0000158?external_source=imdb_id", "find/movie_results.json");

        FindResults findResults = getApiToTest().findById("nm0000158", ExternalSource.IMDB_ID, null);
        assertNotNull(findResults);

        ValidatorConfig validatorConfig = ValidatorConfig.builder()
            .emptyCollectionFieldsToIgnore(List.of(
                "uk.co.conoregan.themoviedbapi.model.find.FindResults.personResults",
                "uk.co.conoregan.themoviedbapi.model.find.FindResults.tvSeriesResults",
                "uk.co.conoregan.themoviedbapi.model.find.FindResults.tvSeasonResults",
                "uk.co.conoregan.themoviedbapi.model.find.FindResults.tvEpisodeResults",
                "uk.co.conoregan.themoviedbapi.model.find.FindResults.movieResults.originCountry"
            ))
            .build();
        TestUtils.validateAbstractJsonMappingFields(findResults, validatorConfig);
    }

    /**
     * Test for {@link TmdbFind#findById(String, ExternalSource, String)} with person results.
     */
    @Test
    public void testFindByIdPersonResults() throws IOException, TmdbException {
        requests.expectGet("/3/find/nm0000158?external_source=imdb_id", "find/person_results.json");

        FindResults findResults = getApiToTest().findById("nm0000158", ExternalSource.IMDB_ID, null);
        assertNotNull(findResults);

        ValidatorConfig validatorConfig = ValidatorConfig.builder()
            .emptyCollectionFieldsToIgnore(List.of(
                "uk.co.conoregan.themoviedbapi.model.find.FindResults.movieResults",
                "uk.co.conoregan.themoviedbapi.model.find.FindResults.tvSeriesResults",
                "uk.co.conoregan.themoviedbapi.model.find.FindResults.tvSeasonResults",
                "uk.co.conoregan.themoviedbapi.model.find.FindResults.tvEpisodeResults"
            ))
            .build();
        TestUtils.validateAbstractJsonMappingFields(findResults, validatorConfig);
    }

    /**
     * Test for {@link TmdbFind#findById(String, ExternalSource, String)} with TV results.
     */
    @Test
    public void testFindByIdTvResults() throws IOException, TmdbException {
        requests.expectGet("/3/find/nm0000158?external_source=imdb_id", "find/tv_results.json");

        FindResults findResults = getApiToTest().findById("nm0000158", ExternalSource.IMDB_ID, null);
        assertNotNull(findResults);

        ValidatorConfig validatorConfig = ValidatorConfig.builder()
            .emptyCollectionFieldsToIgnore(List.of(
                "uk.co.conoregan.themoviedbapi.model.find.FindResults.movieResults",
                "uk.co.conoregan.themoviedbapi.model.find.FindResults.personResults",
                "uk.co.conoregan.themoviedbapi.model.find.FindResults.tvSeasonResults",
                "uk.co.conoregan.themoviedbapi.model.find.FindResults.tvEpisodeResults"
            ))
            .build();
        TestUtils.validateAbstractJsonMappingFields(findResults, validatorConfig);
    }

    /**
     * Test for {@link TmdbFind#findById(String, ExternalSource, String)} with TV season results.
     */
    @Test
    public void testFindByIdTvSeasonResults() throws IOException, TmdbException {
        requests.expectGet("/3/find/nm0000158?external_source=imdb_id", "find/tv_season_results.json");

        FindResults findResults = getApiToTest().findById("nm0000158", ExternalSource.IMDB_ID, null);
        assertNotNull(findResults);

        ValidatorConfig validatorConfig = ValidatorConfig.builder()
            .emptyCollectionFieldsToIgnore(List.of(
                "uk.co.conoregan.themoviedbapi.model.find.FindResults.movieResults",
                "uk.co.conoregan.themoviedbapi.model.find.FindResults.personResults",
                "uk.co.conoregan.themoviedbapi.model.find.FindResults.tvSeriesResults",
                "uk.co.conoregan.themoviedbapi.model.find.FindResults.tvEpisodeResults"
            ))
            .build();
        TestUtils.validateAbstractJsonMappingFields(findResults, validatorConfig);
    }

    /**
     * Test for {@link TmdbFind#findById(String, ExternalSource, String)} with TV episode results.
     */
    @Test
    public void testFindByIdTvEpisodeResults() throws IOException, TmdbException {
        requests.expectGet("/3/find/nm0000158?external_source=imdb_id", "find/tv_episode_results.json");

        FindResults findResults = getApiToTest().findById("nm0000158", ExternalSource.IMDB_ID, null);
        assertNotNull(findResults);

        ValidatorConfig validatorConfig = ValidatorConfig.builder()
            .emptyCollectionFieldsToIgnore(List.of(
                "uk.co.conoregan.themoviedbapi.model.find.FindResults.movieResults",
                "uk.co.conoregan.themoviedbapi.model.find.FindResults.personResults",
                "uk.co.conoregan.themoviedbapi.model.find.FindResults.tvSeriesResults",
                "uk.co.conoregan.themoviedbapi.model.find.FindResults.tvSeasonResults"
            ))
            .build();
        TestUtils.validateAbstractJsonMappingFields(findResults, validatorConfig);
    }
}

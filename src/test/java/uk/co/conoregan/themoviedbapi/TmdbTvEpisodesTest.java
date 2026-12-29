package uk.co.conoregan.themoviedbapi;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Test;
import uk.co.conoregan.themoviedbapi.model.core.AccountStates;
import uk.co.conoregan.themoviedbapi.model.core.responses.ResponseStatus;
import uk.co.conoregan.themoviedbapi.model.core.responses.TmdbResponseException;
import uk.co.conoregan.themoviedbapi.model.core.video.VideoResults;
import uk.co.conoregan.themoviedbapi.model.tv.core.ChangeResults;
import uk.co.conoregan.themoviedbapi.model.tv.core.Translations;
import uk.co.conoregan.themoviedbapi.model.tv.episode.EpisodeCredits;
import uk.co.conoregan.themoviedbapi.model.tv.episode.ExternalIds;
import uk.co.conoregan.themoviedbapi.model.tv.episode.Images;
import uk.co.conoregan.themoviedbapi.model.tv.episode.TvEpisodeDb;
import uk.co.conoregan.themoviedbapi.testutil.TestUtils;
import uk.co.conoregan.themoviedbapi.testutil.ValidatorConfig;
import uk.co.conoregan.themoviedbapi.tools.RequestType;
import uk.co.conoregan.themoviedbapi.tools.TmdbException;
import uk.co.conoregan.themoviedbapi.tools.TmdbResponseCode;
import uk.co.conoregan.themoviedbapi.tools.appendtoresponse.TvEpisodesAppendToResponse;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Tests for {@link TmdbTvEpisodes}.
 */
public class TmdbTvEpisodesTest extends AbstractTmdbApiTest<TmdbTvEpisodes> {
    @Override
    public TmdbTvEpisodes createApiToTest() {
        return getTmdbApi().getTvEpisodes();
    }

    /**
     * Tests {@link TmdbTvEpisodes#getDetails(int, int, int, String, TvEpisodesAppendToResponse...)} with an expected result.
     */
    @Test
    public void testGetDetails() throws IOException, TmdbException {
        requests.expectGet("/3/tv/123/season/1/episode/1?language=en-US", "tv_episodes/details.json");

        TvEpisodeDb tvEpisode = getApiToTest().getDetails(123, 1, 1, "en-US");
        assertNotNull(tvEpisode);

        ValidatorConfig validatorConfig = ValidatorConfig.builder()
            .nullFieldsToIgnore(List.of(
                "uk.co.conoregan.themoviedbapi.model.tv.episode.TvEpisodeDb.accountStates",
                "uk.co.conoregan.themoviedbapi.model.tv.episode.TvEpisodeDb.credits",
                "uk.co.conoregan.themoviedbapi.model.tv.episode.TvEpisodeDb.externalIds",
                "uk.co.conoregan.themoviedbapi.model.tv.episode.TvEpisodeDb.images",
                "uk.co.conoregan.themoviedbapi.model.tv.episode.TvEpisodeDb.translations",
                "uk.co.conoregan.themoviedbapi.model.tv.episode.TvEpisodeDb.videos"
            ))
            .build();
        TestUtils.validateAbstractJsonMappingFields(tvEpisode, validatorConfig);
    }

    /**
     * Tests {@link TmdbTvEpisodes#getDetails(int, int, int, String, TvEpisodesAppendToResponse...)} with an expected result,
     * with append to response.
     */
    @Test
    public void testGetDetailsWithAppendToResponse() throws IOException, TmdbException {
        requests.expectGet(
            "/3/tv/123/season/1/episode/1?language=en-US&append_to_response=account_states%2Ccredits%2Cexternal_ids" +
                "%2Cimages%2Ctranslations%2Cvideos",
            "tv_episodes/details_with_append_to_response.json");

        TvEpisodeDb tvEpisode = getApiToTest().getDetails(123, 1, 1, "en-US", TvEpisodesAppendToResponse.values());
        assertNotNull(tvEpisode);
        TestUtils.validateAbstractJsonMappingFields(tvEpisode);
    }

    @Test
    public void testGetDetailsUsesDistinctSeasonAndEpisodeNumbers() throws IOException {
        // Both successful detail fixtures describe season 1, episode 1.
        requests.expect(RequestType.GET, "/3/tv/123/season/1/episode/2", null, 401, "authentication/validate_key_unsuccessful.json");

        assertThrows(TmdbResponseException.class, () -> getApiToTest().getDetails(123, 1, 2, null));
    }

    /**
     * Tests {@link TmdbTvEpisodes#getAccountStates(int, int, int, String, String)} with an expected result.
     */
    @Test
    public void testGetAccountStates() throws IOException, TmdbException {
        requests.expectGet("/3/tv/123/season/1/episode/2/account_states", "tv_episodes/account_states.json");

        AccountStates accountStates = getApiToTest().getAccountStates(123, 1, 2, null, null);
        assertNotNull(accountStates);
        TestUtils.validateAbstractJsonMappingFields(accountStates);
    }

    /**
     * Tests {@link TmdbTvEpisodes#getChanges(int)} with an expected result.
     */
    @Test
    public void testGetChanges() throws IOException, TmdbException {
        requests.expectGet("/3/tv/episode/1/changes", "tv_episodes/changes.json");

        ChangeResults changeResults = getApiToTest().getChanges(1);
        assertNotNull(changeResults);
        TestUtils.validateAbstractJsonMappingFields(changeResults);
    }

    /**
     * Tests {@link TmdbTvEpisodes#getCredits(int, int, int, String)} with an expected result.
     */
    @Test
    public void testGetCredits() throws IOException, TmdbException {
        requests.expectGet("/3/tv/123/season/1/episode/2/credits?language=en-US", "tv_episodes/credits.json");

        EpisodeCredits credits = getApiToTest().getCredits(123, 1, 2, "en-US");
        assertNotNull(credits);
        TestUtils.validateAbstractJsonMappingFields(credits);
    }

    /**
     * Tests {@link TmdbTvEpisodes#getExternalIds(int, int, int)} with an expected result.
     */
    @Test
    public void testGetExternalIds() throws IOException, TmdbException {
        requests.expectGet("/3/tv/123/season/1/episode/2/external_ids", "tv_episodes/external_ids.json");

        ExternalIds externalIds = getApiToTest().getExternalIds(123, 1, 2);
        assertNotNull(externalIds);
        TestUtils.validateAbstractJsonMappingFields(externalIds);
    }

    /**
     * Tests {@link TmdbTvEpisodes#getImages(int, int, int, String, String...)} with an expected result.
     */
    @Test
    public void testGetImages() throws IOException, TmdbException {
        requests.expectGet("/3/tv/123/season/1/episode/2/images?language=en-US", "tv_episodes/images.json");

        Images images = getApiToTest().getImages(123, 1, 2, "en-US");
        assertNotNull(images);
        TestUtils.validateAbstractJsonMappingFields(images);
    }

    /**
     * Tests {@link TmdbTvEpisodes#getTranslations(int, int, int)} with an expected result.
     */
    @Test
    public void testGetTranslations() throws IOException, TmdbException {
        requests.expectGet("/3/tv/123/season/1/episode/2/translations", "tv_episodes/translations.json");

        Translations translations = getApiToTest().getTranslations(123, 1, 2);
        assertNotNull(translations);
        TestUtils.validateAbstractJsonMappingFields(translations);
    }

    /**
     * Tests {@link TmdbTvEpisodes#getVideos(int, int, int, String, String...)} with an expected result.
     */
    @Test
    public void testGetVideos() throws IOException, TmdbException {
        requests.expectGet("/3/tv/123/season/1/episode/2/videos?language=en-US", "tv_episodes/videos.json");

        VideoResults videoResults = getApiToTest().getVideos(123, 1, 2, "en-US");
        assertNotNull(videoResults);
        TestUtils.validateAbstractJsonMappingFields(videoResults);
    }

    /**
     * Tests {@link TmdbTvEpisodes#addRating(int, int, int, String, String, double)} with an expected result.
     */
    @Test
    public void testAddRating() throws IOException, TmdbException {
        requests.expect(RequestType.POST, "/3/tv/123/season/1/episode/2/rating", Map.of("value", 2.1), "tv_episodes/add_rating.json");

        ResponseStatus responseStatus = getApiToTest().addRating(123, 1, 2, null, null, 2.1);
        assertNotNull(responseStatus);
        TestUtils.validateAbstractJsonMappingFields(responseStatus);
        assertEquals(TmdbResponseCode.SUCCESS, responseStatus.getStatusCode());
    }

    /**
     * Tests {@link TmdbTvEpisodes#deleteRating(int, int, int, String, String)} with an expected result.
     */
    @Test
    public void testDeleteRating() throws IOException, TmdbException {
        requests.expect(RequestType.DELETE, "/3/tv/123/season/1/episode/2/rating", null, "tv_episodes/delete_rating.json");

        ResponseStatus responseStatus = getApiToTest().deleteRating(123, 1, 2, null, null);
        assertNotNull(responseStatus);
        TestUtils.validateAbstractJsonMappingFields(responseStatus);
        assertEquals(TmdbResponseCode.ITEM_DELETED, responseStatus.getStatusCode());
    }
}

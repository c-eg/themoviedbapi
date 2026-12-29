package uk.co.conoregan.themoviedbapi;

import java.io.IOException;
import java.util.List;

import org.junit.jupiter.api.Test;
import uk.co.conoregan.themoviedbapi.model.core.video.VideoResults;
import uk.co.conoregan.themoviedbapi.model.core.watchproviders.ProviderResults;
import uk.co.conoregan.themoviedbapi.model.tv.core.Translations;
import uk.co.conoregan.themoviedbapi.model.tv.core.credits.AggregateCredits;
import uk.co.conoregan.themoviedbapi.model.tv.core.credits.Credits;
import uk.co.conoregan.themoviedbapi.model.tv.season.AccountStateResults;
import uk.co.conoregan.themoviedbapi.model.tv.season.ChangeResults;
import uk.co.conoregan.themoviedbapi.model.tv.season.ExternalIds;
import uk.co.conoregan.themoviedbapi.model.tv.season.Images;
import uk.co.conoregan.themoviedbapi.model.tv.season.TvSeasonDb;
import uk.co.conoregan.themoviedbapi.testutil.TestUtils;
import uk.co.conoregan.themoviedbapi.testutil.ValidatorConfig;
import uk.co.conoregan.themoviedbapi.tools.TmdbException;
import uk.co.conoregan.themoviedbapi.tools.appendtoresponse.TvSeasonsAppendToResponse;

import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * Tests for {@link TmdbTvSeasons}.
 */
public class TmdbTvSeasonsTest extends AbstractTmdbApiTest<TmdbTvSeasons> {
    @Override
    public TmdbTvSeasons createApiToTest() {
        return getTmdbApi().getTvSeasons();
    }

    /**
     * Tests the method {@link TmdbTvSeasons#getDetails(int, int, String, TvSeasonsAppendToResponse...)} with an expected result.
     */
    @Test
    public void testGetDetails() throws IOException, TmdbException {
        requests.expectGet("/3/tv/123/season/1?language=en-US", "tv_seasons/details.json");

        TvSeasonDb tvSeason = getApiToTest().getDetails(123, 1, "en-US");
        assertNotNull(tvSeason);

        ValidatorConfig validatorConfig = ValidatorConfig.builder()
            .nullFieldsToIgnore(List.of(
                "uk.co.conoregan.themoviedbapi.model.tv.season.TvSeasonDb.accountStates",
                "uk.co.conoregan.themoviedbapi.model.tv.season.TvSeasonDb.aggregateCredits",
                "uk.co.conoregan.themoviedbapi.model.tv.season.TvSeasonDb.changes",
                "uk.co.conoregan.themoviedbapi.model.tv.season.TvSeasonDb.credits",
                "uk.co.conoregan.themoviedbapi.model.tv.season.TvSeasonDb.externalIds",
                "uk.co.conoregan.themoviedbapi.model.tv.season.TvSeasonDb.images",
                "uk.co.conoregan.themoviedbapi.model.tv.season.TvSeasonDb.translations",
                "uk.co.conoregan.themoviedbapi.model.tv.season.TvSeasonDb.videos",
                "uk.co.conoregan.themoviedbapi.model.tv.season.TvSeasonDb.watchProviders"
            ))
            .build();
        TestUtils.validateAbstractJsonMappingFields(tvSeason, validatorConfig);
    }

    /**
     * Tests the method {@link TmdbTvSeasons#getDetails(int, int, String, TvSeasonsAppendToResponse...)} with an expected result,
     * with append to response.
     */
    @Test
    public void testGetDetailsWithAppendToResponse() throws IOException, TmdbException {
        requests.expectGet(
            "/3/tv/123/season/1?language=en-US&append_to_response=account_states%2Caggregate_credits%2Ccredits" +
                "%2Cexternal_ids%2Cimages%2Ctranslations%2Cvideos%2Cwatch%2Fproviders",
            "tv_seasons/details_with_append_to_response.json");

        TvSeasonDb tvSeason = getApiToTest().getDetails(123, 1, "en-US", TvSeasonsAppendToResponse.values());
        assertNotNull(tvSeason);

        TestUtils.validateAbstractJsonMappingFields(tvSeason);
    }

    /**
     * Tests the method {@link TmdbTvSeasons#getAccountStates(int, int, String, String)} with an expected result.
     */
    @Test
    public void testGetAccountStates() throws IOException, TmdbException {
        requests.expectGet("/3/tv/123/season/1/account_states?session_id=testSessionId", "tv_seasons/account_states.json");

        AccountStateResults accountStates = getApiToTest().getAccountStates(123, 1, "testSessionId", null);
        assertNotNull(accountStates);
        TestUtils.validateAbstractJsonMappingFields(accountStates);
    }

    /**
     * Tests the method {@link TmdbTvSeasons#getAggregateCredits(int, int, String)} with an expected result.
     */
    @Test
    public void testGetAggregateCredits() throws IOException, TmdbException {
        requests.expectGet("/3/tv/123/season/1/aggregate_credits?language=en-US", "tv_seasons/aggregate_credits.json");

        AggregateCredits aggregateCredits = getApiToTest().getAggregateCredits(123, 1, "en-US");
        assertNotNull(aggregateCredits);
        TestUtils.validateAbstractJsonMappingFields(aggregateCredits);
    }

    /**
     * Tests the method {@link TmdbTvSeasons#getChanges(int, String, String, int)} with an expected result.
     */
    @Test
    public void testGetChanges() throws IOException, TmdbException {
        requests.expectGet("/3/tv/season/123/changes?page=1", "tv_seasons/changes.json");

        ChangeResults changes = getApiToTest().getChanges(123, null, null, 1);
        assertNotNull(changes);
        TestUtils.validateAbstractJsonMappingFields(changes);
    }

    /**
     * Tests the method {@link TmdbTvSeasons#getCredits(int, int, String)} with an expected result.
     */
    @Test
    public void testGetCredits() throws IOException, TmdbException {
        requests.expectGet("/3/tv/123/season/1/credits?language=en-US", "tv_seasons/credits.json");

        Credits credits = getApiToTest().getCredits(123, 1, "en-US");
        assertNotNull(credits);
        TestUtils.validateAbstractJsonMappingFields(credits);
    }

    /**
     * Tests the method {@link TmdbTvSeasons#getExternalIds(int, int)} with an expected result.
     */
    @Test
    public void testGetExternalIds() throws IOException, TmdbException {
        requests.expectGet("/3/tv/123/season/1/external_ids", "tv_seasons/external_ids.json");

        ExternalIds externalIds = getApiToTest().getExternalIds(123, 1);
        assertNotNull(externalIds);
        TestUtils.validateAbstractJsonMappingFields(externalIds);
    }

    /**
     * Tests the method {@link TmdbTvSeasons#getImages(int, int, String, String...)} with an expected result.
     */
    @Test
    public void testGetImages() throws IOException, TmdbException {
        requests.expectGet("/3/tv/123/season/1/images?language=en-US", "tv_seasons/images.json");

        Images images = getApiToTest().getImages(123, 1, "en-US");
        assertNotNull(images);
        TestUtils.validateAbstractJsonMappingFields(images);
    }

    /**
     * Tests the method {@link TmdbTvSeasons#getTranslations(int, int)} with an expected result.
     */
    @Test
    public void testGetTranslations() throws IOException, TmdbException {
        requests.expectGet("/3/tv/123/season/1/translations", "tv_seasons/translations.json");

        Translations translations = getApiToTest().getTranslations(123, 1);
        assertNotNull(translations);
        TestUtils.validateAbstractJsonMappingFields(translations);
    }

    /**
     * Tests the method {@link TmdbTvSeasons#getVideos(int, int, String, String...)} with an expected result.
     */
    @Test
    public void testGetVideos() throws IOException, TmdbException {
        requests.expectGet("/3/tv/123/season/1/videos?language=en-US", "tv_seasons/videos.json");

        VideoResults videos = getApiToTest().getVideos(123, 1, "en-US");
        assertNotNull(videos);
        TestUtils.validateAbstractJsonMappingFields(videos);
    }

    /**
     * Tests the method {@link TmdbTvSeasons#getWatchProviders(int, int, String)} with an expected result.
     */
    @Test
    public void testGetWatchProviders() throws IOException, TmdbException {
        requests.expectGet("/3/tv/123/season/1/watch/providers?language=en-US", "tv_seasons/watch_providers.json");

        ProviderResults watchProviders = getApiToTest().getWatchProviders(123, 1, "en-US");
        assertNotNull(watchProviders);

        TestUtils.validateAbstractJsonMappingFields(watchProviders);
    }
}

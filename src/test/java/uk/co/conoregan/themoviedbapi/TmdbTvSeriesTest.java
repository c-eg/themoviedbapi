package uk.co.conoregan.themoviedbapi;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Test;
import uk.co.conoregan.themoviedbapi.model.core.AccountStates;
import uk.co.conoregan.themoviedbapi.model.core.ReviewResultsPage;
import uk.co.conoregan.themoviedbapi.model.core.TvKeywords;
import uk.co.conoregan.themoviedbapi.model.core.TvSeriesResultsPage;
import uk.co.conoregan.themoviedbapi.model.core.responses.ResponseStatus;
import uk.co.conoregan.themoviedbapi.model.core.video.VideoResults;
import uk.co.conoregan.themoviedbapi.model.core.watchproviders.ProviderResults;
import uk.co.conoregan.themoviedbapi.model.tv.core.ChangeResults;
import uk.co.conoregan.themoviedbapi.model.tv.core.credits.AggregateCredits;
import uk.co.conoregan.themoviedbapi.model.tv.core.credits.Credits;
import uk.co.conoregan.themoviedbapi.model.tv.series.AlternativeTitleResults;
import uk.co.conoregan.themoviedbapi.model.tv.series.ContentRatingResults;
import uk.co.conoregan.themoviedbapi.model.tv.series.EpisodeGroupResults;
import uk.co.conoregan.themoviedbapi.model.tv.series.ExternalIds;
import uk.co.conoregan.themoviedbapi.model.tv.series.Images;
import uk.co.conoregan.themoviedbapi.model.tv.series.ScreenedTheatricallyResults;
import uk.co.conoregan.themoviedbapi.model.tv.series.Translations;
import uk.co.conoregan.themoviedbapi.model.tv.series.TvSeriesDb;
import uk.co.conoregan.themoviedbapi.model.tv.series.TvSeriesListResultsPage;
import uk.co.conoregan.themoviedbapi.testutil.TestUtils;
import uk.co.conoregan.themoviedbapi.testutil.ValidatorConfig;
import uk.co.conoregan.themoviedbapi.tools.RequestType;
import uk.co.conoregan.themoviedbapi.tools.TmdbException;
import uk.co.conoregan.themoviedbapi.tools.TmdbResponseCode;
import uk.co.conoregan.themoviedbapi.tools.appendtoresponse.TvSeriesAppendToResponse;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * Tests for {@link TmdbTvSeries}.
 */
public class TmdbTvSeriesTest extends AbstractTmdbApiTest<TmdbTvSeries> {
    @Override
    public TmdbTvSeries createApiToTest() {
        return getTmdbApi().getTvSeries();
    }

    /**
     * Test for {@link TmdbTvSeries#getDetails(int, String, TvSeriesAppendToResponse...)} with an expected result.
     */
    @Test
    public void testGetDetails() throws IOException, TmdbException {
        requests.expectGet("/3/tv/123?language=en-US", "tv_series/details.json");

        TvSeriesDb tvSeries = getApiToTest().getDetails(123, "en-US");
        assertNotNull(tvSeries);

        ValidatorConfig validatorConfig = ValidatorConfig.builder()
            .nullFieldsToIgnore(List.of(
                "uk.co.conoregan.themoviedbapi.model.tv.series.TvSeriesDb.accountStates",
                "uk.co.conoregan.themoviedbapi.model.tv.series.TvSeriesDb.aggregateCredits",
                "uk.co.conoregan.themoviedbapi.model.tv.series.TvSeriesDb.alternativeTitles",
                "uk.co.conoregan.themoviedbapi.model.tv.series.TvSeriesDb.changes",
                "uk.co.conoregan.themoviedbapi.model.tv.series.TvSeriesDb.contentRatings",
                "uk.co.conoregan.themoviedbapi.model.tv.series.TvSeriesDb.credits",
                "uk.co.conoregan.themoviedbapi.model.tv.series.TvSeriesDb.episodeGroups",
                "uk.co.conoregan.themoviedbapi.model.tv.series.TvSeriesDb.externalIds",
                "uk.co.conoregan.themoviedbapi.model.tv.series.TvSeriesDb.images",
                "uk.co.conoregan.themoviedbapi.model.tv.series.TvSeriesDb.keywords",
                "uk.co.conoregan.themoviedbapi.model.tv.series.TvSeriesDb.lists",
                "uk.co.conoregan.themoviedbapi.model.tv.series.TvSeriesDb.recommendations",
                "uk.co.conoregan.themoviedbapi.model.tv.series.TvSeriesDb.reviews",
                "uk.co.conoregan.themoviedbapi.model.tv.series.TvSeriesDb.screenedTheatrically",
                "uk.co.conoregan.themoviedbapi.model.tv.series.TvSeriesDb.similar",
                "uk.co.conoregan.themoviedbapi.model.tv.series.TvSeriesDb.translations",
                "uk.co.conoregan.themoviedbapi.model.tv.series.TvSeriesDb.videos",
                "uk.co.conoregan.themoviedbapi.model.tv.series.TvSeriesDb.watchProviders"
            ))
            .build();
        TestUtils.validateAbstractJsonMappingFields(tvSeries, validatorConfig);
    }

    /**
     * Test for {@link TmdbTvSeries#getDetails(int, String, TvSeriesAppendToResponse...)} with an expected result, with append to response.
     */
    @Test
    public void testGetDetailsWithAppendToResponse() throws IOException, TmdbException {
        requests.expectGet(
            "/3/tv/123?language=en-US&append_to_response=account_states%2Caggregate_credits%2Calternative_titles" +
                "%2Cchanges%2Ccontent_ratings%2Ccredits%2Cepisode_groups%2Cexternal_ids%2Cimages%2Ckeywords%2Clists" +
                "%2Crecommendations%2Creviews%2Cscreened_theatrically%2Csimilar%2Ctranslations%2Cvideos%2Cwatch%2Fproviders",
            "tv_series/details_with_append_to_response.json");

        TvSeriesDb tvSeries = getApiToTest().getDetails(123, "en-US", TvSeriesAppendToResponse.values());
        assertNotNull(tvSeries);

        TestUtils.validateAbstractJsonMappingFields(tvSeries);
    }

    /**
     * Test for {@link TmdbTvSeries#getAccountStates(int, String, String)} with an expected result.
     */
    @Test
    public void testGetAccountStates() throws IOException, TmdbException {
        requests.expectGet("/3/tv/123/account_states?session_id=testSessionId", "tv_series/account_states.json");

        AccountStates accountStates = getApiToTest().getAccountStates(123, "testSessionId", null);
        assertNotNull(accountStates);
        TestUtils.validateAbstractJsonMappingFields(accountStates);
    }

    /**
     * Test for {@link TmdbTvSeries#getAggregateCredits(int, String)} with an expected result.
     */
    @Test
    public void testGetAggregateCredits() throws IOException, TmdbException {
        requests.expectGet("/3/tv/123/aggregate_credits?language=en-US", "tv_series/aggregate_credits.json");

        AggregateCredits aggregateCredits = getApiToTest().getAggregateCredits(123, "en-US");
        assertNotNull(aggregateCredits);
        TestUtils.validateAbstractJsonMappingFields(aggregateCredits);
    }

    /**
     * Test for {@link TmdbTvSeries#getAlternativeTitles(int)} with an expected result.
     */
    @Test
    public void testGetAlternativeTitles() throws IOException, TmdbException {
        requests.expectGet("/3/tv/123/alternative_titles", "tv_series/alternative_titles.json");

        AlternativeTitleResults alternativeTitles = getApiToTest().getAlternativeTitles(123);
        assertNotNull(alternativeTitles);
        TestUtils.validateAbstractJsonMappingFields(alternativeTitles);
    }

    /**
     * Test for {@link TmdbTvSeries#getChanges(int, String, String, Integer)} with an expected result.
     */
    @Test
    public void testGetChanges() throws IOException, TmdbException {
        requests.expectGet("/3/tv/123/changes?page=1", "tv_series/changes.json");

        ChangeResults changes = getApiToTest().getChanges(123, null, null, 1);
        assertNotNull(changes);
        TestUtils.validateAbstractJsonMappingFields(changes);
    }

    /**
     * Test for {@link TmdbTvSeries#getContentRatings(int)} with an expected result.
     */
    @Test
    public void testGetContentRatings() throws IOException, TmdbException {
        requests.expectGet("/3/tv/123/content_ratings", "tv_series/content_ratings.json");

        ContentRatingResults contentRatings = getApiToTest().getContentRatings(123);
        assertNotNull(contentRatings);
        TestUtils.validateAbstractJsonMappingFields(contentRatings);
    }

    /**
     * Test for {@link TmdbTvSeries#getCredits(int, String)} with an expected result.
     */
    @Test
    public void testGetCredits() throws IOException, TmdbException {
        requests.expectGet("/3/tv/123/credits?language=en-US", "tv_series/credits.json");

        Credits credits = getApiToTest().getCredits(123, "en-US");
        assertNotNull(credits);
        TestUtils.validateAbstractJsonMappingFields(credits);
    }

    /**
     * Test for {@link TmdbTvSeries#getEpisodeGroups(int)} with an expected result.
     */
    @Test
    public void testGetEpisodeGroups() throws IOException, TmdbException {
        requests.expectGet("/3/tv/123/episode_groups", "tv_series/episode_groups.json");

        EpisodeGroupResults episodeGroups = getApiToTest().getEpisodeGroups(123);
        assertNotNull(episodeGroups);
        TestUtils.validateAbstractJsonMappingFields(episodeGroups);
    }

    /**
     * Test for {@link TmdbTvSeries#getExternalIds(int)} with an expected result.
     */
    @Test
    public void testGetExternalIds() throws IOException, TmdbException {
        requests.expectGet("/3/tv/123/external_ids", "tv_series/external_ids.json");

        ExternalIds externalIds = getApiToTest().getExternalIds(123);
        assertNotNull(externalIds);
        TestUtils.validateAbstractJsonMappingFields(externalIds);
    }

    /**
     * Test for {@link TmdbTvSeries#getImages(int, String, String...)} with an expected result.
     */
    @Test
    public void testGetImages() throws IOException, TmdbException {
        requests.expectGet("/3/tv/123/images", "tv_series/images.json");

        Images images = getApiToTest().getImages(123, null);
        assertNotNull(images);
        TestUtils.validateAbstractJsonMappingFields(images);
    }

    /**
     * Test for {@link TmdbTvSeries#getKeywords(int)} with an expected result.
     */
    @Test
    public void testGetKeywords() throws IOException, TmdbException {
        requests.expectGet("/3/tv/123/keywords", "tv_series/keywords.json");

        TvKeywords keywords = getApiToTest().getKeywords(123);
        assertNotNull(keywords);
        TestUtils.validateAbstractJsonMappingFields(keywords);
    }

    /**
     * Test for {@link TmdbTvSeries#getLatest()} with an expected result.
     */
    @Test
    public void testGetLatest() throws IOException, TmdbException {
        requests.expectGet("/3/tv/latest", "tv_series/latest.json");

        TvSeriesDb latest = getApiToTest().getLatest();
        assertNotNull(latest);

        ValidatorConfig validatorConfig = ValidatorConfig.builder()
            .nullFieldsToIgnore(List.of(
                "uk.co.conoregan.themoviedbapi.model.tv.series.TvSeriesDb.accountStates",
                "uk.co.conoregan.themoviedbapi.model.tv.series.TvSeriesDb.aggregateCredits",
                "uk.co.conoregan.themoviedbapi.model.tv.series.TvSeriesDb.alternativeTitles",
                "uk.co.conoregan.themoviedbapi.model.tv.series.TvSeriesDb.changes",
                "uk.co.conoregan.themoviedbapi.model.tv.series.TvSeriesDb.contentRatings",
                "uk.co.conoregan.themoviedbapi.model.tv.series.TvSeriesDb.credits",
                "uk.co.conoregan.themoviedbapi.model.tv.series.TvSeriesDb.episodeGroups",
                "uk.co.conoregan.themoviedbapi.model.tv.series.TvSeriesDb.externalIds",
                "uk.co.conoregan.themoviedbapi.model.tv.series.TvSeriesDb.images",
                "uk.co.conoregan.themoviedbapi.model.tv.series.TvSeriesDb.keywords",
                "uk.co.conoregan.themoviedbapi.model.tv.series.TvSeriesDb.lists",
                "uk.co.conoregan.themoviedbapi.model.tv.series.TvSeriesDb.recommendations",
                "uk.co.conoregan.themoviedbapi.model.tv.series.TvSeriesDb.reviews",
                "uk.co.conoregan.themoviedbapi.model.tv.series.TvSeriesDb.screenedTheatrically",
                "uk.co.conoregan.themoviedbapi.model.tv.series.TvSeriesDb.similar",
                "uk.co.conoregan.themoviedbapi.model.tv.series.TvSeriesDb.translations",
                "uk.co.conoregan.themoviedbapi.model.tv.series.TvSeriesDb.videos",
                "uk.co.conoregan.themoviedbapi.model.tv.series.TvSeriesDb.watchProviders"
            ))
            .build();
        TestUtils.validateAbstractJsonMappingFields(latest, validatorConfig);
    }

    /**
     * Test for {@link TmdbTvSeries#getLists(int, String, Integer)} with an expected result.
     */
    @Test
    public void testGetLists() throws IOException, TmdbException {
        requests.expectGet("/3/tv/123/lists", "tv_series/lists.json");

        TvSeriesListResultsPage lists = getApiToTest().getLists(123, null, null);
        assertNotNull(lists);
        TestUtils.validateAbstractJsonMappingFields(lists);
    }

    /**
     * Test for {@link TmdbTvSeries#getRecommendations(int, String, Integer)} with an expected result.
     */
    @Test
    public void testGetRecommendations() throws IOException, TmdbException {
        requests.expectGet("/3/tv/123/recommendations", "tv_series/recommendations.json");

        TvSeriesResultsPage recommendations = getApiToTest().getRecommendations(123, null, null);
        assertNotNull(recommendations);
        TestUtils.validateAbstractJsonMappingFields(recommendations);
    }

    /**
     * Test for {@link TmdbTvSeries#getReviews(int, String, Integer)} with an expected result.
     */
    @Test
    public void testGetReviews() throws IOException, TmdbException {
        requests.expectGet("/3/tv/123/reviews", "tv_series/reviews.json");

        ReviewResultsPage reviews = getApiToTest().getReviews(123, null, null);
        assertNotNull(reviews);
        TestUtils.validateAbstractJsonMappingFields(reviews);
    }

    /**
     * Test for {@link TmdbTvSeries#getScreenedTheatrically(int)} with an expected result.
     */
    @Test
    public void testGetScreenedTheatrically() throws IOException, TmdbException {
        requests.expectGet("/3/tv/123/screened_theatrically", "tv_series/screened_theatrically.json");

        ScreenedTheatricallyResults screenedTheatrically = getApiToTest().getScreenedTheatrically(123);
        assertNotNull(screenedTheatrically);
        TestUtils.validateAbstractJsonMappingFields(screenedTheatrically);
    }

    /**
     * Test for {@link TmdbTvSeries#getSimilar(int, String, Integer)} with an expected result.
     */
    @Test
    public void testGetSimilar() throws IOException, TmdbException {
        requests.expectGet("/3/tv/123/similar", "tv_series/similar.json");

        TvSeriesResultsPage similar = getApiToTest().getSimilar(123, null, null);
        assertNotNull(similar);
        TestUtils.validateAbstractJsonMappingFields(similar);
    }

    /**
     * Test for {@link TmdbTvSeries#getTranslations(int)} with an expected result.
     */
    @Test
    public void testGetTranslations() throws IOException, TmdbException {
        requests.expectGet("/3/tv/123/translations", "tv_series/translations.json");

        Translations translations = getApiToTest().getTranslations(123);
        assertNotNull(translations);
        TestUtils.validateAbstractJsonMappingFields(translations);
    }

    /**
     * Test for {@link TmdbTvSeries#getVideos(int, String, String...)} with an expected result.
     */
    @Test
    public void testGetVideos() throws IOException, TmdbException {
        requests.expectGet("/3/tv/123/videos", "tv_series/videos.json");

        VideoResults videos = getApiToTest().getVideos(123, null);
        assertNotNull(videos);
        TestUtils.validateAbstractJsonMappingFields(videos);
    }

    @Test
    public void testGetVideosWithVideoLanguages() throws IOException, TmdbException {
        requests.expectGet("/3/tv/123/videos?include_video_language=en%2Cit", "tv_series/videos.json");

        assertNotNull(getApiToTest().getVideos(123, null, "en", "it"));
    }

    /**
     * Test for {@link TmdbTvSeries#getWatchProviders(int)} with an expected result.
     */
    @Test
    public void testGetWatchProviders() throws IOException, TmdbException {
        requests.expectGet("/3/tv/123/watch/providers", "tv_series/watch_providers.json");

        ProviderResults watchProviders = getApiToTest().getWatchProviders(123);
        assertNotNull(watchProviders);

        TestUtils.validateAbstractJsonMappingFields(watchProviders);
    }

    /**
     * Test for {@link TmdbTvSeries#addRating(int, String, String, double)} with an expected result.
     */
    @Test
    public void testAddRating() throws IOException, TmdbException {
        requests.expect(RequestType.POST, "/3/tv/123/rating", Map.of("value", 2.1), "tv_series/add_rating.json");

        ResponseStatus responseStatus = getApiToTest().addRating(123, null, null, 2.1);
        assertNotNull(responseStatus);
        TestUtils.validateAbstractJsonMappingFields(responseStatus);
        assertEquals(TmdbResponseCode.SUCCESS, responseStatus.getStatusCode());
    }

    /**
     * Test for {@link TmdbTvSeries#deleteRating(int, String, String)} with an expected result.
     */
    @Test
    public void testDeleteRating() throws IOException, TmdbException {
        requests.expect(RequestType.DELETE, "/3/tv/123/rating", null, "tv_series/delete_rating.json");

        ResponseStatus responseStatus = getApiToTest().deleteRating(123, null, null);
        assertNotNull(responseStatus);
        TestUtils.validateAbstractJsonMappingFields(responseStatus);
        assertEquals(TmdbResponseCode.ITEM_DELETED, responseStatus.getStatusCode());
    }
}

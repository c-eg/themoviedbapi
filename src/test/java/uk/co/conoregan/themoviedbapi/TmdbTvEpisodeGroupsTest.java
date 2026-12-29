package uk.co.conoregan.themoviedbapi;

import java.io.IOException;

import org.junit.jupiter.api.Test;
import uk.co.conoregan.themoviedbapi.model.tv.episodegroups.EpisodeGroupType;
import uk.co.conoregan.themoviedbapi.model.tv.episodegroups.TvEpisodeGroups;
import uk.co.conoregan.themoviedbapi.testutil.TestUtils;
import uk.co.conoregan.themoviedbapi.tools.TmdbException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * Tests for {@link TmdbTvEpisodeGroups}.
 */
public class TmdbTvEpisodeGroupsTest extends AbstractTmdbApiTest<TmdbTvEpisodeGroups> {
    @Override
    public TmdbTvEpisodeGroups createApiToTest() {
        return getTmdbApi().getTvEpisodeGroups();
    }

    /**
     * Tests {@link TmdbTvEpisodeGroups#getDetails(String)} with an expected result.
     */
    @Test
    public void testGetDetails() throws IOException, TmdbException {
        requests.expectGet("/3/tv/episode_group/5acfef37c3a36842e400333f", "tv_episode_groups/details.json");

        TvEpisodeGroups tvEpisodeGroups = getApiToTest().getDetails("5acfef37c3a36842e400333f");
        assertNotNull(tvEpisodeGroups);
        TestUtils.validateAbstractJsonMappingFields(tvEpisodeGroups);
    }

    /**
     * Tests the json value of type is mapped to the correct value of {@link EpisodeGroupType}.
     */
    @Test
    public void testEpisodeGroupType() throws IOException, TmdbException {
        requests.expectGet("/3/tv/episode_group/5acfef37c3a36842e400333f", "tv_episode_groups/details.json");

        TvEpisodeGroups tvEpisodeGroups = getApiToTest().getDetails("5acfef37c3a36842e400333f");
        assertEquals(EpisodeGroupType.DIGITAL, tvEpisodeGroups.getType());
    }
}

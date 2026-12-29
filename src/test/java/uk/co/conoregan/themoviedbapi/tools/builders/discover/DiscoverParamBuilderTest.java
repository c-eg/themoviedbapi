package uk.co.conoregan.themoviedbapi.tools.builders.discover;

import java.util.Map;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class DiscoverParamBuilderTest {
    @Test
    void voteCountLimitsAcceptPositiveValuesAndZero() {
        DiscoverMovieParamBuilder builder = new DiscoverMovieParamBuilder()
            .voteCountGte(2.5)
            .voteCountLte(250);

        assertEquals(Map.of("vote_count.gte", "2.5", "vote_count.lte", "250.0"), builder.getParameterMap());

        builder.voteCountGte(0).voteCountLte(0);
        assertEquals(Map.of("vote_count.gte", "0.0", "vote_count.lte", "0.0"), builder.getParameterMap());
    }

    @Test
    void negativeVoteCountsLeaveExistingLimitsIntact() {
        DiscoverTvParamBuilder builder = new DiscoverTvParamBuilder().voteCountGte(5).voteCountLte(50);

        assertInvalid("Vote count must be >= 0", () -> builder.voteCountGte(-0.5));
        assertInvalid("Vote count must be >= 0", () -> builder.voteCountLte(-0.5));
        assertEquals(Map.of("vote_count.gte", "5.0", "vote_count.lte", "50.0"), builder.getParameterMap());
    }

    @Test
    void voteAveragesRuntimesAndNetworksAllowZeroButPagesStartAtOne() {
        DiscoverTvParamBuilder builder = new DiscoverTvParamBuilder()
            .voteAverageGte(0).voteAverageLte(0)
            .withRuntimeGte(0).withRuntimeLte(0)
            .withNetworks(0).page(1);

        assertInvalid("Vote average must be >= 0", () -> builder.voteAverageGte(-0.1));
        assertInvalid("Vote average must be >= 0", () -> builder.voteAverageLte(-0.1));
        assertInvalid("Runtime must be >= 0", () -> builder.withRuntimeGte(-1));
        assertInvalid("Runtime must be >= 0", () -> builder.withRuntimeLte(-1));
        assertInvalid("withNetworks must be be >= 0", () -> builder.withNetworks(-1));
        assertInvalid("Page must be greater than 0", () -> builder.page(0));
        assertEquals(Map.of(
            "vote_average.gte", "0.0", "vote_average.lte", "0.0",
            "with_runtime.gte", "0", "with_runtime.lte", "0",
            "with_networks", "0", "page", "1"
        ), builder.getParameterMap());
    }

    private static void assertInvalid(String message, Executable filter) {
        assertEquals(message, assertThrows(IllegalArgumentException.class, filter).getMessage());
    }
}

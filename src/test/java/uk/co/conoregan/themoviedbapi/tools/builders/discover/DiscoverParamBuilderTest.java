package uk.co.conoregan.themoviedbapi.tools.builders.discover;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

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

    @ParameterizedTest
    @CsvSource({
        "true,  '7|3', '20|5', '9|8', 'rent|buy'",
        "false, '7,3', '20,5', '9,8', 'rent,buy'"
    })
    void sharedListsRespectTheRequestedOperator(boolean orQuery, String companies, String keywords, String providers, String types) {
        DiscoverMovieParamBuilder builder = new DiscoverMovieParamBuilder()
            .withCompanies(List.of(7, 3), orQuery)
            .withKeywords(List.of(20, 5), orQuery)
            .withWatchProviders(List.of(9, 8), orQuery)
            .withWatchMonetizationTypes(List.of("rent", "buy"), orQuery);

        assertEquals(Map.of(
            "with_companies", companies, "with_keywords", keywords,
            "with_watch_providers", providers, "with_watch_monetization_types", types
        ), builder.getParameterMap());
    }

    @ParameterizedTest
    @CsvSource({"true, '2|1'", "false, '2,1'"})
    void movieAndTvListsRespectTheRequestedOperator(boolean orQuery, String expected) {
        List<Integer> ids = List.of(2, 1);
        DiscoverMovieParamBuilder movie = new DiscoverMovieParamBuilder()
            .withCast(ids, orQuery).withCrew(ids, orQuery)
            .withPeople(ids, orQuery).withReleaseType(ids, orQuery);
        DiscoverTvParamBuilder tv = new DiscoverTvParamBuilder()
            .withStatus(ids, orQuery).withType(ids, orQuery);

        assertEquals(Map.of(
            "with_cast", expected, "with_crew", expected, "with_people", expected, "with_release_type", expected
        ), movie.getParameterMap());
        assertEquals(Map.of("with_status", expected, "with_type", expected), tv.getParameterMap());
    }

    @Test
    void exclusionsUseCommasEvenAlongsideOrFilters() {
        DiscoverTvParamBuilder builder = new DiscoverTvParamBuilder()
            .withGenres(List.of(12, 28), true)
            .withoutGenres(List.of(14, 53))
            .withoutCompanies(List.of(13, 11))
            .withoutKeywords(List.of("space travel", "aliens"))
            .withoutWatchProviders(List.of(8, 9));

        assertEquals(Map.of(
            "with_genres", "12|28", "without_genres", "14,53", "without_companies", "13,11",
            "without_keywords", "space travel,aliens", "without_watch_providers", "8,9"
        ), builder.getParameterMap());
    }

    @Test
    void tvFiltersRespectACustomParameterMap() {
        DiscoverTvParamBuilder tv = new DiscoverTvParamBuilder() {
            private final Map<String, String> filters = new HashMap<>();

            @Override
            protected Map<String, String> getParams() {
                return filters;
            }

            @Override
            public Map<String, String> getParameterMap() {
                return filters;
            }
        };

        tv.withNetworks(8).withType(List.of(1, 2), true);

        assertEquals(Map.of("with_networks", "8", "with_type", "1|2"), tv.getParameterMap());
    }

    @Test
    void missingListsReportWhichFilterIsInvalid() {
        DiscoverMovieParamBuilder movie = new DiscoverMovieParamBuilder();
        DiscoverTvParamBuilder tv = new DiscoverTvParamBuilder();

        assertInvalid("With genres must be set", () -> movie.withGenres(null, true));
        assertInvalid("Cast must be set", () -> movie.withCast(List.of(), false));
        assertInvalid("crewIds must be set", () -> movie.withCrew(null, true));
        assertInvalid("statusIds must be set", () -> tv.withStatus(List.of(), true));
        assertInvalid("Without keywords must be set", () -> tv.withoutKeywords(null));
        assertInvalid("Watch monetization types must be set", () -> tv.withWatchMonetizationTypes(List.of(), false));
    }

    @Test
    void nullElementsAreRejectedForIdsAndRenderedAsTextForStrings() {
        DiscoverMovieParamBuilder builder = new DiscoverMovieParamBuilder()
            .withWatchMonetizationTypes(Arrays.asList("rent", null), true);

        assertThrows(NullPointerException.class, () -> builder.withGenres(Arrays.asList(12, null), false));
        assertEquals(Map.of("with_watch_monetization_types", "rent|null"), builder.getParameterMap());
    }

    private static void assertInvalid(String message, Executable filter) {
        assertEquals(message, assertThrows(IllegalArgumentException.class, filter).getMessage());
    }
}

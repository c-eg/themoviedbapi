package uk.co.conoregan.themoviedbapi;

import java.net.URI;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.junit.jupiter.api.Test;
import uk.co.conoregan.themoviedbapi.tools.RequestType;
import uk.co.conoregan.themoviedbapi.tools.TmdbException;
import uk.co.conoregan.themoviedbapi.tools.TmdbRequest;
import uk.co.conoregan.themoviedbapi.tools.TmdbResponse;
import uk.co.conoregan.themoviedbapi.tools.builders.discover.DiscoverMovieParamBuilder;
import uk.co.conoregan.themoviedbapi.tools.builders.discover.DiscoverTvParamBuilder;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TmdbDiscoverRequestTest {
    private TmdbRequest request;
    private final TmdbDiscover discover = new TmdbApi(sent -> {
        request = sent;
        return new TmdbResponse(200, "{\"page\":1,\"results\":[],\"total_pages\":0,\"total_results\":0}");
    }).getDiscover();

    @Test
    void movieCombinesOrGenresWithVoteLimitsAndReleaseFilters() throws TmdbException {
        DiscoverMovieParamBuilder movie = new DiscoverMovieParamBuilder()
            .voteCountGte(10).voteCountLte(250)
            .voteAverageGte(6.5).voteAverageLte(9)
            .withGenres(List.of(12, 28), true)
            .withCast(List.of(42, 11), false)
            .withCrew(List.of(37, 39), true)
            .withPeople(List.of(61, 23), false)
            .withReleaseType(List.of(2, 3), true);
        movie.getParameterMap().put("region", "GB");

        discover.getMovie(movie);

        assertRequest("/3/discover/movie", "12%7C28", Map.of(
            "vote_count.gte", "10.0", "vote_count.lte", "250.0",
            "vote_average.gte", "6.5", "vote_average.lte", "9.0",
            "with_genres", "12|28", "with_cast", "42,11", "with_crew", "37|39",
            "with_people", "61,23", "with_release_type", "2|3", "region", "GB"
        ));
    }

    @Test
    void tvCombinesAndGenresWithRuntimeAndSeriesFilters() throws TmdbException {
        DiscoverTvParamBuilder tv = new DiscoverTvParamBuilder()
            .withGenres(List.of(12, 28), false)
            .voteCountLte(0)
            .withRuntimeGte(20).withRuntimeLte(60)
            .withNetworks(8)
            .withStatus(List.of(0, 2), true)
            .withType(List.of(4, 3), false)
            .timezone("America/New_York");

        discover.getTv(tv);

        assertRequest("/3/discover/tv", "12%2C28", Map.of(
            "with_genres", "12,28", "vote_count.lte", "0.0",
            "with_runtime.gte", "20", "with_runtime.lte", "60",
            "with_networks", "8", "with_status", "0|2", "with_type", "4,3",
            "timezone", "America/New_York"
        ));
    }

    private void assertRequest(String path, String encodedGenres, Map<String, String> expected) {
        assertEquals(RequestType.GET, request.requestType());
        assertNull(request.jsonBody());
        URI uri = URI.create(request.url());
        assertEquals(path, uri.getPath());

        List<String> pairs = List.of(uri.getRawQuery().split("&"));
        assertTrue(pairs.contains("with_genres=" + encodedGenres), uri::getRawQuery);
        Map<String, String> params = pairs.stream()
            .map(pair -> pair.split("=", 2))
            .collect(Collectors.toMap(pair -> pair[0], pair -> URLDecoder.decode(pair[1], StandardCharsets.UTF_8)));
        assertEquals(expected, params);
    }
}

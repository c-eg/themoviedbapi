package uk.co.conoregan.themoviedbapi.testutil;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import lombok.Builder;
import lombok.Getter;
import uk.co.conoregan.themoviedbapi.model.core.MovieResultsPage;

/**
 * Validation configuration to customise how {@link AbstractJsonMappingValidator} validates.
 */
@Builder
@Getter
public class ValidatorConfig {
    /** Movie list and search responses omit the origin_country returned by movie details. */
    public static final ValidatorConfig MOVIE_RESULTS_WITHOUT_ORIGIN_COUNTRY = ValidatorConfig.builder()
        .emptyCollectionFieldsToIgnore(List.of(MovieResultsPage.class.getName() + ".results.originCountry"))
        .build();

    /** Exact indexed paths for fields the fixture expects Jackson to leave in getNewItems(). */
    @Builder.Default
    private Set<String> expectedUnknownFields = Set.of();

    @Builder.Default
    private List<String> nullFieldsToIgnore = List.of();

    @Builder.Default
    private List<String> emptyCollectionFieldsToIgnore = List.of();

    @Builder.Default
    private List<String> nullContainingCollectionFieldsToIgnore = List.of();

    @Builder.Default
    private List<String> emptyMapFieldsToIgnore = List.of();

    @Builder.Default
    private List<String> nullContainingMapFieldsToIgnore = List.of();

    /**
     * The movie-shaped KnownFor model leaves these four TV fields unmapped at the specified credits.
     */
    public static ValidatorConfig forPeopleWithTvCredits(String... creditPaths) {
        Set<String> expectedFields = new HashSet<>();
        for (String path : creditPaths) {
            for (String field : List.of("first_air_date", "name", "original_name", "origin_country")) {
                expectedFields.add(path + "." + field);
            }
        }
        return builder().expectedUnknownFields(expectedFields).build();
    }
}

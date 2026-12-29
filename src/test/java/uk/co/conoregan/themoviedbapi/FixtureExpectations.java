package uk.co.conoregan.themoviedbapi;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import uk.co.conoregan.themoviedbapi.model.core.MovieResultsPage;
import uk.co.conoregan.themoviedbapi.testutil.ValidatorConfig;

/**
 * Mapping expectations shared by API response fixtures.
 */
public final class FixtureExpectations {
    public static final ValidatorConfig MOVIE_RESULTS_WITHOUT_ORIGIN_COUNTRY = ValidatorConfig.builder()
        .emptyCollectionFieldsToIgnore(List.of(MovieResultsPage.class.getName() + ".results.originCountry"))
        .build();

    // KnownFor maps movie credits, leaving these fields unmapped on TV credits.
    private static final List<String> UNMAPPED_TV_FIELDS = List.of("first_air_date", "name", "original_name", "origin_country");

    private FixtureExpectations() {
    }

    static ValidatorConfig peopleWithTvCredits(String... creditPaths) {
        Set<String> expectedFields = new LinkedHashSet<>();
        for (String path : creditPaths) {
            for (String field : UNMAPPED_TV_FIELDS) {
                expectedFields.add(path + "." + field);
            }
        }
        return ValidatorConfig.builder().expectedUnknownFields(expectedFields).build();
    }
}

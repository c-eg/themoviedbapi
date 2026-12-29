package uk.co.conoregan.themoviedbapi.testutil;

import java.util.List;
import java.util.Set;

import lombok.Builder;
import lombok.Getter;

/**
 * Validation configuration to customise how {@link AbstractJsonMappingValidator} validates.
 */
@Builder
@Getter
public class ValidatorConfig {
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
}

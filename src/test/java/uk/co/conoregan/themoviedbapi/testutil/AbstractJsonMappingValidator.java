package uk.co.conoregan.themoviedbapi.testutil;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.regex.Pattern;

import com.fasterxml.jackson.databind.node.TextNode;
import uk.co.conoregan.themoviedbapi.model.core.AbstractJsonMapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Validates an {@link AbstractJsonMapping} object's fields.
 */
public class AbstractJsonMappingValidator {
    private static final Pattern SIMPLE_KEY = Pattern.compile("[a-zA-Z_][a-zA-Z0-9_-]*");

    private final List<String> nullFields = new ArrayList<>();
    private final List<String> emptyCollections = new ArrayList<>();
    private final List<String> nullContainingCollection = new ArrayList<>();
    private final List<String> emptyMaps = new ArrayList<>();
    private final List<String> nullContainingMaps = new ArrayList<>();
    private final Set<String> unknownFields = new LinkedHashSet<>();

    private final ValidatorConfig validatorConfig;

    /**
     * Creates a new instance of the validator.
     *
     * @param objectToCheck the object to check.
     */
    public AbstractJsonMappingValidator(AbstractJsonMapping objectToCheck) {
        this(objectToCheck, ValidatorConfig.builder().build());
    }

    /**
     * Creates a new instance of the validator.
     *
     * @param objectToCheck   the object to check.
     * @param validatorConfig the validator's config.
     */
    public AbstractJsonMappingValidator(AbstractJsonMapping objectToCheck, ValidatorConfig validatorConfig) {
        this.validatorConfig = validatorConfig;

        collectUnknownFields("$", objectToCheck);
        visitFields(objectToCheck, objectToCheck.getClass().getName(), this::checkFixtureField);
    }

    AbstractJsonMappingValidator(List<? extends AbstractJsonMapping> items) {
        this.validatorConfig = ValidatorConfig.builder().build();

        collectUnknownFields("$", items);
        checkFixtureField("$", items);
    }

    /**
     * Checks every mapped object for unknown fields, then checks the fixture's null and empty field expectations.
     */
    public void validateAll() {
        validateUnknownFields();
        validateNullFields();
        validateEmptyCollections();
        validateNullContainingCollections();
        validateEmptyMaps();
        validateNullContainingMaps();
    }

    private void validateFields(List<String> fieldsToValidate, List<String> fieldsToIgnore, String errorMessage) {
        List<String> offendingFields = fieldsToValidate.stream()
            .filter(field -> !fieldsToIgnore.contains(field))
            .toList();
        assertTrue(offendingFields.isEmpty(), errorMessage.formatted(offendingFields, fieldsToIgnore));
    }

    private void validateNullFields() {
        validateFields(
            nullFields,
            validatorConfig.getNullFieldsToIgnore(),
            "Null fields found: %s. Fields ignored: %s"
        );
    }

    private void validateEmptyCollections() {
        validateFields(
            emptyCollections,
            validatorConfig.getEmptyCollectionFieldsToIgnore(),
            "Empty collections found in: %s. Fields ignored: %s"
        );
    }

    private void validateNullContainingCollections() {
        validateFields(
            nullContainingCollection,
            validatorConfig.getNullContainingCollectionFieldsToIgnore(),
            "Collections containing null found: %s. Fields ignored: %s"
        );
    }

    private void validateEmptyMaps() {
        validateFields(
            emptyMaps,
            validatorConfig.getEmptyMapFieldsToIgnore(),
            "Empty maps found: %s. Fields ignored: %s"
        );
    }

    private void validateNullContainingMaps() {
        validateFields(
            nullContainingMaps,
            validatorConfig.getNullContainingMapFieldsToIgnore(),
            "Maps containing null found: %s. Fields ignored: %s"
        );
    }

    private void validateUnknownFields() {
        Set<String> unexpected = new LinkedHashSet<>(unknownFields);
        unexpected.removeAll(validatorConfig.getExpectedUnknownFields());
        assertTrue(unexpected.isEmpty(), () -> "Unknown JSON fields: " + unexpected);

        Set<String> missing = new LinkedHashSet<>(validatorConfig.getExpectedUnknownFields());
        missing.removeAll(unknownFields);
        assertTrue(missing.isEmpty(), () -> "Expected unmapped fields missing: " + missing);
    }

    private void collectUnknownFields(String path, Object value) {
        if (value instanceof AbstractJsonMapping mapping) {
            for (String name : mapping.getNewItems().keySet()) {
                unknownFields.add(path + keySegment(name, false));
            }
            visitFields(mapping, path, this::collectUnknownFields);
        }
        else if (value instanceof Collection<?> collection) {
            int index = 0;
            for (Object item : collection) {
                collectUnknownFields(path + "[" + index + "]", item);
                index++;
            }
        }
        else if (value instanceof Map<?, ?> map) {
            map.forEach((key, item) -> collectUnknownFields(path + keySegment(String.valueOf(key), true), item));
        }
    }

    // Quote literal keys that could otherwise be mistaken for nested fields or indexes.
    private static String keySegment(String key, boolean mapKey) {
        if (!SIMPLE_KEY.matcher(key).matches()) {
            return "[" + TextNode.valueOf(key) + "]";
        }
        return mapKey ? "[" + key + "]" : "." + key;
    }

    // Fixtures describe the first item in each collection. Later items can legitimately omit optional data.
    private void checkFixtureField(String fieldName, Object value) {
        if (value == null) {
            nullFields.add(fieldName);
        }
        else if (value instanceof AbstractJsonMapping mapping) {
            visitFields(mapping, fieldName, this::checkFixtureField);
        }
        else if (value instanceof Collection<?> collection) {
            if (collection.isEmpty()) {
                emptyCollections.add(fieldName);
            }
            else {
                Object sample = collection.iterator().next();
                if (sample == null) {
                    nullContainingCollection.add(fieldName);
                }
                else if (sample instanceof AbstractJsonMapping mapping) {
                    visitFields(mapping, fieldName, this::checkFixtureField);
                }
            }
        }
        else if (value instanceof Map<?, ?> map) {
            if (map.isEmpty()) {
                emptyMaps.add(fieldName);
            }
            for (Object item : map.values()) {
                if (item == null) {
                    nullContainingMaps.add(fieldName);
                }
                else if (item instanceof AbstractJsonMapping mapping) {
                    visitFields(mapping, fieldName, this::checkFixtureField);
                }
            }
        }
    }

    private static void visitFields(AbstractJsonMapping mapping, String path, BiConsumer<String, Object> visitor) {
        Class<?> clazz = mapping.getClass();
        while (clazz != AbstractJsonMapping.class) {
            for (Field field : clazz.getDeclaredFields()) {
                field.setAccessible(true);
                try {
                    visitor.accept(path + "." + field.getName(), field.get(mapping));
                }
                catch (IllegalAccessException exception) {
                    throw new IllegalStateException("Cannot inspect " + field, exception);
                }
            }

            clazz = clazz.getSuperclass();
        }
    }
}

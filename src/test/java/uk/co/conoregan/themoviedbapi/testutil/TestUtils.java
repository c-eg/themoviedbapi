package uk.co.conoregan.themoviedbapi.testutil;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;

import org.apache.commons.io.IOUtils;
import uk.co.conoregan.themoviedbapi.model.core.AbstractJsonMapping;

/**
 * Test utilities.
 */
public final class TestUtils {
    private TestUtils() {
    }

    /**
     * Reads a test file from the 'resources' folder.
     *
     * @param fileName the file name.
     * @return the file content.
     * @throws IOException if an error occurs.
     */
    public static String readTestFile(String fileName) throws IOException {
        try (InputStream is = TestUtils.class.getClassLoader().getResourceAsStream(fileName)) {
            if (is == null) {
                throw new IOException("File not found: " + fileName);
            }

            return IOUtils.toString(is, StandardCharsets.UTF_8);
        }
    }

    /**
     * Checks all mapped objects for unknown fields and the fixture sample for missing data.
     */
    public static void validateAbstractJsonMappingFields(AbstractJsonMapping objectToCheck) {
        validateAbstractJsonMappingFields(objectToCheck, ValidatorConfig.builder().build());
    }

    /**
     * Checks all mapped objects for unknown fields and the fixture sample for missing data using the given expectations.
     */
    public static void validateAbstractJsonMappingFields(AbstractJsonMapping objectToCheck, ValidatorConfig validatorConfig) {
        AbstractJsonMappingValidator abstractJsonMappingValidator = new AbstractJsonMappingValidator(objectToCheck, validatorConfig);
        abstractJsonMappingValidator.validateAll();
    }

    /**
     * Checks a list returned directly by an endpoint, using its first item as the fixture sample.
     */
    public static void validateAbstractJsonMappingFields(List<? extends AbstractJsonMapping> items) {
        new AbstractJsonMappingValidator(items).validateAll();
    }
}

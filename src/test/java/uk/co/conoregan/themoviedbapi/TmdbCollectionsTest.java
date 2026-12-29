package uk.co.conoregan.themoviedbapi;

import java.io.IOException;
import java.util.List;

import org.junit.jupiter.api.Test;
import uk.co.conoregan.themoviedbapi.model.collections.CollectionInfo;
import uk.co.conoregan.themoviedbapi.model.collections.Images;
import uk.co.conoregan.themoviedbapi.model.collections.Translation;
import uk.co.conoregan.themoviedbapi.testutil.TestUtils;
import uk.co.conoregan.themoviedbapi.tools.TmdbException;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * Tests for {@link TmdbCollections}.
 */
public class TmdbCollectionsTest extends AbstractTmdbApiTest<TmdbCollections> {
    @Override
    public TmdbCollections createApiToTest() {
        return getTmdbApi().getCollections();
    }

    /**
     * Tests the {@link TmdbCollections#getDetails(Integer, String)} with an expected result.
     */
    @Test
    public void testGetDetails() throws IOException, TmdbException {
        int collectionId = 1;
        String language = "en";

        requests.expectGet("/3/collection/1?language=en", "collections/details.json");

        CollectionInfo collectionInfo = getApiToTest().getDetails(collectionId, language);
        assertNotNull(collectionInfo);
        TestUtils.validateAbstractJsonMappingFields(collectionInfo);
    }

    /**
     * Tests the {@link TmdbCollections#getImages(Integer, String, String...)} with an expected result.
     * This test only check the collectionId & language parameters
     */
    @Test
    public void testGetImages() throws IOException, TmdbException {
        int collectionId = 1;
        String language = "en";

        requests.expectGet("/3/collection/1/images?language=en", "collections/images.json");

        Images images = getApiToTest().getImages(collectionId, language);
        assertNotNull(images);
        TestUtils.validateAbstractJsonMappingFields(images);
    }

    /**
     * Tests the {@link TmdbCollections#getImages(Integer, String, String...)} with an expected result.
     * This test only check the collectionId & includeImageLanguage parameters
     */
    @Test
    public void testGetImagesMultipleLanguages() throws IOException, TmdbException {
        int collectionId = 1;
        String[] includeImageLanguage = new String[] {"en", "it"};

        requests.expectGet("/3/collection/1/images?include_image_language=en%2Cit", "collections/images.json");

        Images images = getApiToTest().getImages(collectionId, null, includeImageLanguage);
        assertNotNull(images);
        TestUtils.validateAbstractJsonMappingFields(images);
    }

    /**
     * Tests the {@link TmdbCollections#getTranslations(Integer)} with an expected result.
     */
    @Test
    public void testGetTranslations() throws IOException, TmdbException {
        int collectionId = 1;

        requests.expectGet("/3/collection/1/translations", "collections/translations.json");

        List<Translation> translations = getApiToTest().getTranslations(collectionId);
        assertFalse(translations.isEmpty());
    }
}

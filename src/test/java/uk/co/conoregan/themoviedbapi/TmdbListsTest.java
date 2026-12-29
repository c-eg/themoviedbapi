package uk.co.conoregan.themoviedbapi;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Test;
import uk.co.conoregan.themoviedbapi.model.core.responses.ResponseStatus;
import uk.co.conoregan.themoviedbapi.model.lists.ListDetails;
import uk.co.conoregan.themoviedbapi.model.lists.ListItemStatus;
import uk.co.conoregan.themoviedbapi.model.lists.MovieListCreationStatus;
import uk.co.conoregan.themoviedbapi.testutil.TestUtils;
import uk.co.conoregan.themoviedbapi.testutil.ValidatorConfig;
import uk.co.conoregan.themoviedbapi.tools.RequestType;
import uk.co.conoregan.themoviedbapi.tools.TmdbException;
import uk.co.conoregan.themoviedbapi.tools.TmdbResponseCode;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * Tests for {@link TmdbLists}.
 */
public class TmdbListsTest extends AbstractTmdbApiTest<TmdbLists> {
    @Override
    public TmdbLists createApiToTest() {
        return getTmdbApi().getLists();
    }

    /**
     * Tests {@link TmdbLists#addMovie(Integer, String, Integer)} with an expected result.
     */
    @Test
    public void testAddMovie() throws IOException, TmdbException {
        requests.expect(RequestType.POST, "/3/list/123/add_item?session_id=testSessionId", Map.of("media_id", 456), "lists/add_movie.json");

        ResponseStatus responseStatus = getApiToTest().addMovie(123, "testSessionId", 456);
        assertNotNull(responseStatus);
        TestUtils.validateAbstractJsonMappingFields(responseStatus);
        assertEquals(TmdbResponseCode.ITEM_UPDATED, responseStatus.getStatusCode());
    }

    /**
     * Tests {@link TmdbLists#checkItemStatus(Integer, String, Integer)} with an expected result.
     */
    @Test
    public void testCheckItemStatus() throws IOException, TmdbException {
        requests.expectGet("/3/list/123/item_status?language=en-US", "lists/check_item_status.json");

        ListItemStatus listItemStatus = getApiToTest().checkItemStatus(123, "en-US", null);
        assertNotNull(listItemStatus);
        TestUtils.validateAbstractJsonMappingFields(listItemStatus);
    }

    /**
     * Tests {@link TmdbLists#clear(Integer, String, Boolean)} with an expected result.
     */
    @Test
    public void testClear() throws IOException, TmdbException {
        requests.expect(RequestType.POST, "/3/list/123/clear?session_id=testSessionId&confirm=true", null, "lists/clear.json");

        ResponseStatus responseStatus = getApiToTest().clear(123, "testSessionId", true);
        assertNotNull(responseStatus);
        TestUtils.validateAbstractJsonMappingFields(responseStatus);
        assertEquals(TmdbResponseCode.ITEM_UPDATED, responseStatus.getStatusCode());
    }

    /**
     * Tests {@link TmdbLists#create(String, String, String, String)} with an expected result.
     */
    @Test
    public void testCreate() throws IOException, TmdbException {
        requests.expect(RequestType.POST, "/3/list?session_id=testSessionId",
            Map.of("name", "testName", "description", "testDescription", "language", "en-US"), "lists/create.json");

        MovieListCreationStatus responseStatus = getApiToTest().create("testSessionId", "testName", "testDescription", "en-US");
        assertNotNull(responseStatus);
        TestUtils.validateAbstractJsonMappingFields(responseStatus);
    }

    /**
     * Tests {@link TmdbLists#delete(Integer, String)} with an expected result.
     */
    @Test
    public void testDelete() throws IOException, TmdbException {
        requests.expect(RequestType.DELETE, "/3/list/123?session_id=testSessionId", null, "lists/delete.json");

        ResponseStatus responseStatus = getApiToTest().delete(123, "testSessionId");
        assertNotNull(responseStatus);
        TestUtils.validateAbstractJsonMappingFields(responseStatus);
        assertEquals(TmdbResponseCode.ITEM_UPDATED, responseStatus.getStatusCode());
    }

    /**
     * Tests {@link TmdbLists#getDetails(Integer, String, Integer)} with an expected result.
     */
    @Test
    public void testGetDetails() throws IOException, TmdbException {
        requests.expectGet("/3/list/123?language=en-US", "lists/details.json");

        ListDetails listDetails = getApiToTest().getDetails(123, "en-US", null);
        assertNotNull(listDetails);

        ValidatorConfig validatorConfig = ValidatorConfig.builder()
            .emptyCollectionFieldsToIgnore(List.of("uk.co.conoregan.themoviedbapi.model.lists.ListDetails.items.originCountry"))
            .build();
        TestUtils.validateAbstractJsonMappingFields(listDetails, validatorConfig);
    }

    /**
     * Tests {@link TmdbLists#removeMovie(Integer, String, Integer)} with an expected result.
     */
    @Test
    public void testRemoveMovie() throws IOException, TmdbException {
        requests.expect(RequestType.POST, "/3/list/123/remove_item?session_id=testSessionId",
            Map.of("media_id", 456), "lists/remove_movie.json");

        ResponseStatus responseStatus = getApiToTest().removeMovie(123, "testSessionId", 456);
        assertNotNull(responseStatus);
        TestUtils.validateAbstractJsonMappingFields(responseStatus);
        assertEquals(TmdbResponseCode.ITEM_DELETED, responseStatus.getStatusCode());
    }
}

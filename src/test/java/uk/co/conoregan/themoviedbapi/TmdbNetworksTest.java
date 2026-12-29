package uk.co.conoregan.themoviedbapi;

import java.io.IOException;

import org.junit.jupiter.api.Test;
import uk.co.conoregan.themoviedbapi.model.core.image.ImageResults;
import uk.co.conoregan.themoviedbapi.model.networks.AlternativeNamesResults;
import uk.co.conoregan.themoviedbapi.model.networks.Network;
import uk.co.conoregan.themoviedbapi.testutil.TestUtils;
import uk.co.conoregan.themoviedbapi.tools.TmdbException;

import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * Tests for {@link TmdbNetworks}.
 */
public class TmdbNetworksTest extends AbstractTmdbApiTest<TmdbNetworks> {
    @Override
    public TmdbNetworks createApiToTest() {
        return getTmdbApi().getNetworks();
    }

    /**
     * Tests the {@link TmdbNetworks#getDetails(int)} with an expected result.
     */
    @Test
    public void testGetMovieChangesList() throws TmdbException, IOException {
        requests.expectGet("/3/network/1", "networks/details.json");

        Network network = getApiToTest().getDetails(1);
        assertNotNull(network);
        TestUtils.validateAbstractJsonMappingFields(network);
    }

    /**
     * Tests the {@link TmdbNetworks#getAlternativeNames(int)} with an expected result.
     */
    @Test
    public void testGetAlternativeNames() throws TmdbException, IOException {
        requests.expectGet("/3/network/1/alternative_names", "networks/alternative_names.json");

        AlternativeNamesResults alternativeNamesResults = getApiToTest().getAlternativeNames(1);
        assertNotNull(alternativeNamesResults);
        TestUtils.validateAbstractJsonMappingFields(alternativeNamesResults);
    }

    /**
     * Tests the {@link TmdbNetworks#getImages(int)} with an expected result.
     */
    @Test
    public void testGetImages() throws TmdbException, IOException {
        requests.expectGet("/3/network/1/images", "networks/images.json");

        ImageResults imageResults = getApiToTest().getImages(1);
        assertNotNull(imageResults);
        TestUtils.validateAbstractJsonMappingFields(imageResults);
    }
}

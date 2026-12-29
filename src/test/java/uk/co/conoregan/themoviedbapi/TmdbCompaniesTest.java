package uk.co.conoregan.themoviedbapi;

import java.io.IOException;

import org.junit.jupiter.api.Test;
import uk.co.conoregan.themoviedbapi.model.companies.AlternativeNamesResultsPage;
import uk.co.conoregan.themoviedbapi.model.companies.Company;
import uk.co.conoregan.themoviedbapi.model.core.image.ImageResults;
import uk.co.conoregan.themoviedbapi.testutil.TestUtils;
import uk.co.conoregan.themoviedbapi.tools.TmdbException;

import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * Tests for {@link TmdbCompanies}.
 */
public class TmdbCompaniesTest extends AbstractTmdbApiTest<TmdbCompanies> {
    @Override
    public TmdbCompanies createApiToTest() {
        return getTmdbApi().getCompanies();
    }

    /**
     * Tests {@link TmdbCompanies#getDetails(Integer)}.
     */
    @Test
    public void testGetDetails() throws IOException, TmdbException {
        requests.expectGet("/3/company/1", "companies/details.json");

        Company company = getApiToTest().getDetails(1);
        assertNotNull(company);
        TestUtils.validateAbstractJsonMappingFields(company);
    }

    /**
     * Tests {@link TmdbCompanies#getAlternativeNames(Integer)}.
     */
    @Test
    public void testGetAlternativeNames() throws IOException, TmdbException {
        requests.expectGet("/3/company/1/alternative_names", "companies/alternative_names.json");

        AlternativeNamesResultsPage alternativeNamesResultsPage = getApiToTest().getAlternativeNames(1);
        assertNotNull(alternativeNamesResultsPage);
        TestUtils.validateAbstractJsonMappingFields(alternativeNamesResultsPage);
    }

    /**
     * Tests {@link TmdbCompanies#getImages(Integer)}.
     */
    @Test
    public void testGetImages() throws IOException, TmdbException {
        requests.expectGet("/3/company/1/images", "companies/images.json");

        ImageResults logoImageResults = getApiToTest().getImages(1);
        assertNotNull(logoImageResults);
        TestUtils.validateAbstractJsonMappingFields(logoImageResults);
    }
}

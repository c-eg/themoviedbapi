package uk.co.conoregan.themoviedbapi;

import java.io.IOException;
import java.util.List;

import org.junit.jupiter.api.Test;
import uk.co.conoregan.themoviedbapi.model.configuration.Configuration;
import uk.co.conoregan.themoviedbapi.model.configuration.Country;
import uk.co.conoregan.themoviedbapi.model.configuration.Job;
import uk.co.conoregan.themoviedbapi.model.configuration.Timezone;
import uk.co.conoregan.themoviedbapi.model.core.Language;
import uk.co.conoregan.themoviedbapi.testutil.TestUtils;
import uk.co.conoregan.themoviedbapi.tools.TmdbException;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * Tests for {@link TmdbConfiguration}.
 */
public class TmdbConfigurationTest extends AbstractTmdbApiTest<TmdbConfiguration> {
    @Override
    public TmdbConfiguration createApiToTest() {
        return getTmdbApi().getConfiguration();
    }

    /**
     * Test for {@link TmdbConfiguration#getDetails()} with an expected result.
     */
    @Test
    public void testGetDetails() throws IOException, TmdbException {
        requests.expectGet("/3/configuration", "configuration/details.json");

        Configuration configuration = getApiToTest().getDetails();
        assertNotNull(configuration);
        TestUtils.validateAbstractJsonMappingFields(configuration);
    }

    /**
     * Test for {@link TmdbConfiguration#getCountries(String)} with an expected result.
     */
    @Test
    public void testGetCountries() throws IOException, TmdbException {
        requests.expectGet("/3/configuration/countries", "configuration/countries.json");

        List<Country> countries = getApiToTest().getCountries(null);
        assertNotNull(countries);
        assertFalse(countries.isEmpty());

        Country country = countries.get(0);
        assertNotNull(country);
        TestUtils.validateAbstractJsonMappingFields(country);
    }

    /**
     * Test for {@link TmdbConfiguration#getJobs()} with an expected result.
     */
    @Test
    public void testGetJobs() throws IOException, TmdbException {
        requests.expectGet("/3/configuration/jobs", "configuration/jobs.json");

        List<Job> jobs = getApiToTest().getJobs();
        assertNotNull(jobs);
        assertFalse(jobs.isEmpty());

        Job job = jobs.get(0);
        assertNotNull(job);
        TestUtils.validateAbstractJsonMappingFields(job);
    }

    /**
     * Test for {@link TmdbConfiguration#getLanguages()} with an expected result.
     */
    @Test
    public void testGetLanguages() throws IOException, TmdbException {
        requests.expectGet("/3/configuration/languages", "configuration/languages.json");

        List<Language> languages = getApiToTest().getLanguages();
        assertNotNull(languages);
        assertFalse(languages.isEmpty());

        Language language = languages.get(0);
        assertNotNull(language);
        TestUtils.validateAbstractJsonMappingFields(language);
    }

    /**
     * Test for {@link TmdbConfiguration#getPrimaryTranslations()} with an expected result.
     */
    @Test
    public void testGetPrimaryTranslations() throws IOException, TmdbException {
        requests.expectGet("/3/configuration/primary_translations", "configuration/primary_translations.json");

        List<String> primaryTranslations = getApiToTest().getPrimaryTranslations();
        assertNotNull(primaryTranslations);
        assertFalse(primaryTranslations.isEmpty());

        String primaryTranslation = primaryTranslations.get(0);
        assertNotNull(primaryTranslation);
    }

    /**
     * Test for {@link TmdbConfiguration#getTimezones()} with an expected result.
     */
    @Test
    public void testGetTimezones() throws IOException, TmdbException {
        requests.expectGet("/3/configuration/timezones", "configuration/timezones.json");

        List<Timezone> timezones = getApiToTest().getTimezones();
        assertNotNull(timezones);
        assertFalse(timezones.isEmpty());

        Timezone timezone = timezones.get(0);
        assertNotNull(timezone);
        TestUtils.validateAbstractJsonMappingFields(timezone);
    }
}

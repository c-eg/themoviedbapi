package uk.co.conoregan.themoviedbapi.tools.builders.discover;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import lombok.AccessLevel;
import lombok.Getter;
import org.apache.commons.lang3.StringUtils;
import uk.co.conoregan.themoviedbapi.tools.ApiUrl;
import uk.co.conoregan.themoviedbapi.tools.builders.ParamBuilder;

/**
 * <p>Abstract class for shared parameters to build a 'discover' parameter map.
 * This allows you to just add the search components you are concerned with.</p>
 * <p>For more information, see: <a href="https://developer.themoviedb.org/reference/discover-movie">Discover movie docs</a> and
 * <a href="https://developer.themoviedb.org/reference/discover-tv">Discover tv docs</a>.</p>
 *
 * @author stuart.boston, c-eg
 * @param <T> The type of the builder
 */
public abstract class DiscoverParamBuilder<T extends DiscoverParamBuilder<T>> implements ParamBuilder {
    protected static final String PARAM_SORT_BY = "sort_by";
    private static final String PARAM_VOTE_AVERAGE_GTE = "vote_average.gte";
    private static final String PARAM_VOTE_AVERAGE_LTE = "vote_average.lte";
    private static final String PARAM_VOTE_COUNT_GTE = "vote_count.gte";
    private static final String PARAM_VOTE_COUNT_LTE = "vote_count.lte";
    private static final String PARAM_WATCH_MONETIZATION_TYPES = "with_watch_monetization_types";
    private static final String PARAM_WATCH_REGION = "watch_region";
    private static final String PARAM_WITHOUT_COMPANIES = "without_companies";
    private static final String PARAM_WITHOUT_GENRES = "without_genres";
    private static final String PARAM_WITHOUT_KEYWORDS = "without_keywords";
    private static final String PARAM_WITHOUT_WATCH_PROVIDERS = "without_watch_providers";
    private static final String PARAM_WITH_COMPANIES = "with_companies";
    private static final String PARAM_WITH_GENRES = "with_genres";
    private static final String PARAM_WITH_KEYWORDS = "with_keywords";
    private static final String PARAM_WITH_ORIGIN_COUNTRY = "with_origin_country";
    private static final String PARAM_WITH_ORIGINAL_LANGUAGE = "with_original_language";
    private static final String PARAM_WITH_RUNTIME_GTE = "with_runtime.gte";
    private static final String PARAM_WITH_RUNTIME_LTE = "with_runtime.lte";
    private static final String PARAM_WITH_WATCH_PROVIDERS = "with_watch_providers";

    private static final String NEGATIVE_VOTE_AVERAGE = "Vote average must be >= 0";
    private static final String NEGATIVE_VOTE_COUNT = "Vote count must be >= 0";
    private static final String NEGATIVE_RUNTIME = "Runtime must be >= 0";

    @Getter(AccessLevel.PROTECTED)
    private final Map<String, String> params = new HashMap<>();

    /**
     * Returns the subclass builder.
     *
     * @return the subclass builder.
     */
    protected abstract T me();

    @Override
    public Map<String, String> getParameterMap() {
        return params;
    }

    public T page(int page) {
        if (page <= 0) {
            throw new IllegalArgumentException("Page must be greater than 0");
        }

        params.put(ApiUrl.PARAM_PAGE, String.valueOf(page));
        return me();
    }

    public T language(String language) {
        if (StringUtils.isBlank(language)) {
            throw new IllegalArgumentException("Language must be set");
        }

        params.put(ApiUrl.PARAM_LANGUAGE, language);
        return me();
    }

    public T includeAdult(boolean includeAdult) {
        params.put(ApiUrl.PARAM_ADULT, String.valueOf(includeAdult));
        return me();
    }

    public T withOriginalLanguage(String withOriginalLanguage) {
        if (StringUtils.isBlank(withOriginalLanguage)) {
            throw new IllegalArgumentException("Original language must be set");
        }

        params.put(PARAM_WITH_ORIGINAL_LANGUAGE, withOriginalLanguage);
        return me();
    }

    public T voteAverageGte(double voteAverageGte) {
        params.put(PARAM_VOTE_AVERAGE_GTE, nonNegative(voteAverageGte, NEGATIVE_VOTE_AVERAGE));
        return me();
    }

    public T voteAverageLte(double voteAverageLte) {
        params.put(PARAM_VOTE_AVERAGE_LTE, nonNegative(voteAverageLte, NEGATIVE_VOTE_AVERAGE));
        return me();
    }

    public T voteCountGte(double voteCountGte) {
        params.put(PARAM_VOTE_COUNT_GTE, nonNegative(voteCountGte, NEGATIVE_VOTE_COUNT));
        return me();
    }

    public T voteCountLte(double voteCountLte) {
        params.put(PARAM_VOTE_COUNT_LTE, nonNegative(voteCountLte, NEGATIVE_VOTE_COUNT));
        return me();
    }

    public T withWatchMonetizationTypes(List<String> withWatchMonetizationTypes, boolean orQuery) {
        params.put(PARAM_WATCH_MONETIZATION_TYPES, joinStrings(withWatchMonetizationTypes, orQuery, "Watch monetization types"));
        return me();
    }

    public T watchRegion(String watchRegion) {
        if (StringUtils.isBlank(watchRegion)) {
            throw new IllegalArgumentException("Watch region must be set");
        }

        params.put(PARAM_WATCH_REGION, watchRegion);
        return me();
    }

    public T withoutCompanies(List<Integer> companies) {
        params.put(PARAM_WITHOUT_COMPANIES, joinIds(companies, false, "Without companies"));
        return me();
    }

    public T withoutGenres(List<Integer> genres) {
        params.put(PARAM_WITHOUT_GENRES, joinIds(genres, false, "Without genres"));
        return me();
    }

    public T withoutKeywords(List<String> keywords) {
        params.put(PARAM_WITHOUT_KEYWORDS, joinStrings(keywords, false, "Without keywords"));
        return me();
    }

    public T withoutWatchProviders(List<Integer> watchProviders) {
        params.put(PARAM_WITHOUT_WATCH_PROVIDERS, joinIds(watchProviders, false, "Without watch providers"));
        return me();
    }

    public T withCompanies(List<Integer> companyIds, boolean orQuery) {
        params.put(PARAM_WITH_COMPANIES, joinIds(companyIds, orQuery, "With companies"));
        return me();
    }

    public T withGenres(List<Integer> genreIds, boolean orQuery) {
        params.put(PARAM_WITH_GENRES, joinIds(genreIds, orQuery, "With genres"));
        return me();
    }

    public T withKeywords(List<Integer> keywordIds, boolean orQuery) {
        params.put(PARAM_WITH_KEYWORDS, joinIds(keywordIds, orQuery, "With keywords"));
        return me();
    }

    public T withOriginCountry(String originCountry) {
        if (StringUtils.isBlank(originCountry)) {
            throw new IllegalArgumentException("Origin country must be set");
        }

        params.put(PARAM_WITH_ORIGIN_COUNTRY, originCountry);
        return me();
    }

    public T withRuntimeGte(int runtimeGte) {
        params.put(PARAM_WITH_RUNTIME_GTE, nonNegative(runtimeGte, NEGATIVE_RUNTIME));
        return me();
    }

    public T withRuntimeLte(int runtimeLte) {
        params.put(PARAM_WITH_RUNTIME_LTE, nonNegative(runtimeLte, NEGATIVE_RUNTIME));
        return me();
    }

    public T withWatchProviders(List<Integer> watchProviderIds, boolean orQuery) {
        params.put(PARAM_WITH_WATCH_PROVIDERS, joinIds(watchProviderIds, orQuery, "With watch providers"));
        return me();
    }

    static String nonNegative(Number value, String errorMessage) {
        if (value.doubleValue() < 0) {
            throw new IllegalArgumentException(errorMessage);
        }

        return value.toString();
    }

    static String joinIds(List<Integer> ids, boolean orQuery, String label) {
        requireNonEmpty(ids, label);
        return ids.stream().map(Object::toString).collect(Collectors.joining(delimiter(orQuery)));
    }

    private static String joinStrings(List<String> values, boolean orQuery, String label) {
        requireNonEmpty(values, label);
        return String.join(delimiter(orQuery), values);
    }

    private static void requireNonEmpty(List<?> values, String label) {
        if (values == null || values.isEmpty()) {
            throw new IllegalArgumentException(label + " must be set");
        }
    }

    private static String delimiter(boolean orQuery) {
        return orQuery ? "|" : ",";
    }
}

package com.project.fitness.constants.api;

public final class ActivityPaths {
    public final static String BASE = ApiPaths.API_V1 + "/activities";

    public final static String RECOMMENDATIONS = "{activityId}/recommendations";
    public final static String WILDCARD = BASE + "/**";
}

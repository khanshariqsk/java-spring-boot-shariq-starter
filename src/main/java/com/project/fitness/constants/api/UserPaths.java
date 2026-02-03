package com.project.fitness.constants.api;

public final class UserPaths {
    public final static String BASE = ApiPaths.API_V1 + "/users";

    public final static String ACTIVITIES = "/{userId}/activities";
    public final static String RECOMMENDATIONS = "/{userId}/recommendations";

    public static final String WILDCARD = BASE + "/**";
}

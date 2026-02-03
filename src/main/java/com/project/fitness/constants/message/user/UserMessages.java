package com.project.fitness.constants.message.user;

import com.project.fitness.constants.message.activity.ActivityEntityNames;
import com.project.fitness.constants.message.common.CommonMessages;
import com.project.fitness.constants.message.recommendation.RecommendationEntityNames;

public final class UserMessages {
    private static final String BASE_NAME = UserEntityNames.USER;

    private UserMessages() {
    }

    //  <========================== Success Messages ===============================>
    public static final String USER_CREATED = BASE_NAME + " " + CommonMessages.CREATED_SUCCESSFULLY;

    public static final String USER_ACTIVITIES_FETCHED =
            BASE_NAME + " " + ActivityEntityNames.ACTIVITIES_LC + " " + CommonMessages.FETCHED_SUCCESSFULLY;

    public static final String USER_RECOMMENDATIONS_FETCHED =
            BASE_NAME + " " + RecommendationEntityNames.RECOMMENDATIONS_LC + " " + CommonMessages.FETCHED_SUCCESSFULLY;

    public static final String USER_LOGGED_IN_SUCCESSFULLY =
            BASE_NAME + " " + CommonMessages.LOGGED_IN_SUCCESSFULLY;

    //  <========================== Error Messages ===============================>
    public static final String USER_NOT_FOUND =
            BASE_NAME + " " + CommonMessages.NOT_FOUND;

    public static final String USER_ALREADY_EXISTS =
            BASE_NAME + " " + CommonMessages.ALREADY_EXISTS;
}

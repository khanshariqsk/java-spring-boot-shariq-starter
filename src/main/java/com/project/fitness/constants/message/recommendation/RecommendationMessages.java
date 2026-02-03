package com.project.fitness.constants.message.recommendation;

import com.project.fitness.constants.message.common.CommonMessages;

public final class RecommendationMessages {
    private static final String BASE_NAME = RecommendationEntityNames.RECOMMENDATION;
    private static final String BASE_NAME_PLURAL = RecommendationEntityNames.RECOMMENDATIONS;

    private RecommendationMessages() {
    }

    //  <========================== Success Messages ===============================>
    public static final String RECOMMENDATION_CREATED = BASE_NAME + " " + CommonMessages.CREATED_SUCCESSFULLY;

    public static final String RECOMMENDATIONS_FETCHED =
            BASE_NAME_PLURAL + " " + CommonMessages.FETCHED_SUCCESSFULLY;


    //  <========================== Error Messages ===============================>
    public static final String RECOMMENDATION_NOT_FOUND = BASE_NAME + " " + CommonMessages.NOT_FOUND;
}

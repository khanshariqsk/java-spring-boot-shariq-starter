package com.project.fitness.controller;

import com.project.fitness.config.security.principal.CurrentUserPrincipal;
import com.project.fitness.constants.api.UserPaths;
import com.project.fitness.constants.message.user.UserMessages;
import com.project.fitness.dto.activity.response.ActivityResponse;
import com.project.fitness.dto.common.ApiResponse;
import com.project.fitness.dto.recommendation.response.RecommendationResponse;
import com.project.fitness.service.activity.ActivityService;
import com.project.fitness.service.recommendation.RecommendationService;
import com.project.fitness.util.ApiResponseUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping(UserPaths.BASE)
public class UserController extends ApiResponseUtil {

    private final ActivityService activityService;
    private final RecommendationService recommendationService;

    @GetMapping(UserPaths.ACTIVITIES)
    public ResponseEntity<ApiResponse<List<ActivityResponse>>> getUserActivities(@PathVariable String userId) {
        List<ActivityResponse> activities = activityService.getUserActivities(userId);
        return ok(UserMessages.USER_ACTIVITIES_FETCHED, activities);
    }

    @GetMapping(UserPaths.RECOMMENDATIONS)
    public ResponseEntity<ApiResponse<List<RecommendationResponse>>> getUserRecommendations(@PathVariable String userId) {
        List<RecommendationResponse> recommendations = recommendationService.getRecommendationsWithUserAndActivityByUserId(userId);
        return ok(UserMessages.USER_RECOMMENDATIONS_FETCHED, recommendations);
    }
}

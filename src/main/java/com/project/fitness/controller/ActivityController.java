package com.project.fitness.controller;

import com.project.fitness.constants.api.ActivityPaths;
import com.project.fitness.constants.message.activity.ActivityMessages;
import com.project.fitness.dto.activity.request.CreateActivityRequest;
import com.project.fitness.dto.activity.response.ActivityResponse;
import com.project.fitness.dto.common.ApiResponse;
import com.project.fitness.dto.recommendation.response.RecommendationResponse;
import com.project.fitness.service.activity.ActivityService;
import com.project.fitness.service.recommendation.RecommendationService;
import com.project.fitness.util.ApiResponseUtil;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping(ActivityPaths.BASE)
public class ActivityController extends ApiResponseUtil {

    private final ActivityService activityService;
    private final RecommendationService recommendationService;

    @PostMapping
    public ResponseEntity<ApiResponse<ActivityResponse>> create(@Valid @RequestBody CreateActivityRequest request) {
        ActivityResponse activity = activityService.createActivity(request);
        return created(ActivityMessages.ACTIVITY_CREATED, activity);
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<ActivityResponse>>> getAll() {
        List<ActivityResponse> activities = activityService.getActivities();
        return ok(ActivityMessages.ACTIVITIES_FETCHED, activities);
    }

    @GetMapping(ActivityPaths.RECOMMENDATIONS)
    public ResponseEntity<ApiResponse<List<RecommendationResponse>>> getActivityRecommendations(@PathVariable String activityId) {
        List<RecommendationResponse> recommendations = recommendationService.getRecommendationsWithUserAndActivityByActivityId(activityId);
        return ok(ActivityMessages.ACTIVITY_RECOMMENDATIONS_FETCHED, recommendations);
    }
}

package com.project.fitness.controller;

import com.project.fitness.constants.api.RecommendationPaths;
import com.project.fitness.constants.message.recommendation.RecommendationMessages;
import com.project.fitness.dto.common.ApiResponse;
import com.project.fitness.dto.recommendation.request.CreateRecommendationRequest;
import com.project.fitness.dto.recommendation.response.RecommendationResponse;
import com.project.fitness.service.recommendation.RecommendationService;
import com.project.fitness.util.ApiResponseUtil;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping(RecommendationPaths.BASE)
public class RecommendationController extends ApiResponseUtil {

    private final RecommendationService recommendationService;

    @PostMapping
    public ResponseEntity<ApiResponse<RecommendationResponse>> create(@Valid @RequestBody CreateRecommendationRequest request) {
        RecommendationResponse recommendation = recommendationService.createRecommendation(request);
        return created(RecommendationMessages.RECOMMENDATION_CREATED, recommendation);
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<RecommendationResponse>>> getAll() {
        List<RecommendationResponse> recommendations = recommendationService.getRecommendationsWithUserAndActivity();
        return ok(RecommendationMessages.RECOMMENDATIONS_FETCHED, recommendations);
    }
}

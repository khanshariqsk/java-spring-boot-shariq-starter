package com.project.fitness.dto.recommendation.response;

import com.project.fitness.dto.activity.response.ActivityResponse;
import com.project.fitness.dto.auth.response.UserResponse;

import java.time.LocalDateTime;
import java.util.List;

public record RecommendationResponse(

        String id,
        String type,
        String recommendation,

        List<String> improvements,
        List<String> suggestions,
        List<String> safety,

        UserResponse user,
        ActivityResponse activity,

        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {}

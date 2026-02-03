package com.project.fitness.dto.recommendation.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;

import java.util.List;

public record CreateRecommendationRequest(
        @NotBlank
        String type,

        @NotBlank
        String recommendation,

        @NotEmpty
        List<@NotBlank String> improvements,

        @NotEmpty
        List<@NotBlank String> suggestions,

        @NotEmpty
        List<@NotBlank String> safety,

        @NotBlank
        String userId,

        @NotBlank
        String activityId
) {
}

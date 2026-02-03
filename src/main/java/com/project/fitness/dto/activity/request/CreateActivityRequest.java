package com.project.fitness.dto.activity.request;

import com.project.fitness.enums.activity.ActivityType;
import jakarta.validation.constraints.*;

import java.time.LocalDateTime;
import java.util.Map;

public record CreateActivityRequest(

        @NotNull
        @Positive
        Integer duration,

        @NotNull
        @Positive
        Integer caloriesBurned,

        @NotNull
        @PastOrPresent
        LocalDateTime startTime,

        @NotNull
        ActivityType type,

        @NotNull
        @Size(max = 20)
        Map<String, Object> additionalAttributes,

        @NotBlank
        String userId
) {
}

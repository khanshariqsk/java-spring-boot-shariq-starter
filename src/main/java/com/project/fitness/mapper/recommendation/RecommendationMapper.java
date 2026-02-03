package com.project.fitness.mapper.recommendation;

import com.project.fitness.dto.activity.response.ActivityResponse;
import com.project.fitness.dto.auth.response.UserResponse;
import com.project.fitness.dto.recommendation.response.RecommendationResponse;
import com.project.fitness.entity.Recommendation;
import com.project.fitness.mapper.activity.ActivityMapper;
import com.project.fitness.mapper.user.UserMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class RecommendationMapper {

    private final UserMapper userMapper;
    private final ActivityMapper activityMapper;

    public RecommendationResponse toResponse(Recommendation recommendation) {

        UserResponse userResponse =
                userMapper.toResponse(recommendation.getUser());

        ActivityResponse activityResponse =
                activityMapper.toResponse(recommendation.getActivity());

        return new RecommendationResponse(
                recommendation.getId(),
                recommendation.getType(),
                recommendation.getRecommendation(),
                recommendation.getImprovements(),
                recommendation.getSuggestions(),
                recommendation.getSafety(),
                userResponse,
                activityResponse,
                recommendation.getCreatedAt(),
                recommendation.getUpdatedAt()
        );
    }
}

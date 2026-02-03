package com.project.fitness.service.recommendation;

import com.project.fitness.constants.message.activity.ActivityMessages;
import com.project.fitness.constants.message.user.UserMessages;
import com.project.fitness.dto.recommendation.request.CreateRecommendationRequest;
import com.project.fitness.dto.recommendation.response.RecommendationResponse;
import com.project.fitness.entity.Activity;
import com.project.fitness.entity.Recommendation;
import com.project.fitness.entity.User;
import com.project.fitness.exception.NotFoundException;
import com.project.fitness.mapper.recommendation.RecommendationMapper;
import com.project.fitness.repository.ActivityRepository;
import com.project.fitness.repository.RecommendationRepository;
import com.project.fitness.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RecommendationService {

    private final RecommendationRepository recommendationRepository;
    private final UserRepository userRepository;
    private final ActivityRepository activityRepository;
    private final RecommendationMapper recommendationMapper;

    @Transactional
    public RecommendationResponse createRecommendation(CreateRecommendationRequest request) {
        User user = userRepository.findById(request.userId()).orElseThrow(() -> new NotFoundException(UserMessages.USER_NOT_FOUND));

        Activity activity = activityRepository.findById(request.activityId()).orElseThrow(() -> new NotFoundException(ActivityMessages.ACTIVITY_NOT_FOUND));

        Recommendation recommendation = new Recommendation(request.type(), request.recommendation(), request.improvements(), request.suggestions(), request.safety(), user, activity);

        Recommendation createdRecommendation = recommendationRepository.save(recommendation);
        return recommendationMapper.toResponse(createdRecommendation);
    }

    @Transactional(readOnly = true)
    public List<RecommendationResponse> getRecommendationsWithUserAndActivity() {
        List<Recommendation> recommendations = recommendationRepository.findRecommendationsWithUserAndActivity();

        return recommendations.stream().map(recommendationMapper::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public List<RecommendationResponse> getRecommendationsWithUserAndActivityByUserId(String userId) {
        List<Recommendation> recommendations = recommendationRepository.findRecommendationsWithUserAndActivityByUserId(userId);

        return recommendations.stream().map(recommendationMapper::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public List<RecommendationResponse> getRecommendationsWithUserAndActivityByActivityId(String activityId) {
        List<Recommendation> recommendations = recommendationRepository.findRecommendationsWithUserAndActivityByActivityId(activityId);

        return recommendations.stream().map(recommendationMapper::toResponse).toList();
    }
}

package com.project.fitness.service.activity;

import com.project.fitness.constants.message.user.UserMessages;
import com.project.fitness.dto.activity.request.CreateActivityRequest;
import com.project.fitness.dto.activity.response.ActivityResponse;
import com.project.fitness.entity.Activity;
import com.project.fitness.entity.User;
import com.project.fitness.exception.NotFoundException;
import com.project.fitness.mapper.activity.ActivityMapper;
import com.project.fitness.repository.ActivityRepository;
import com.project.fitness.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ActivityService {
    private final UserRepository userRepository;
    private final ActivityRepository activityRepository;
    private final ActivityMapper activityMapper;

    @Transactional
    public ActivityResponse createActivity(CreateActivityRequest request) {
        User foundUser = userRepository.findById(request.userId()).orElseThrow(() -> new NotFoundException(UserMessages.USER_NOT_FOUND));

        Activity activity = new Activity(request.duration(), request.caloriesBurned(), request.startTime(), request.type(), request.additionalAttributes(), foundUser);

        Activity createdActivity = activityRepository.save(activity);
        return activityMapper.toResponse(createdActivity);
    }

    @Transactional(readOnly = true)
    public List<ActivityResponse> getActivities() {
        List<Activity> activities = activityRepository.findAll();
        return activities.stream().map(activityMapper::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public List<ActivityResponse> getUserActivities(String userId) {
        List<Activity> activities = activityRepository.findByUserId(userId);
        return activities.stream().map(activityMapper::toResponse).toList();
    }
}

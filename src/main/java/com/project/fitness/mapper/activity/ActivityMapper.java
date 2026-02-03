package com.project.fitness.mapper.activity;


import com.project.fitness.dto.activity.response.ActivityResponse;
import com.project.fitness.entity.Activity;
import org.springframework.stereotype.Component;

@Component
public class ActivityMapper {
    public ActivityResponse toResponse(Activity activity) {
        return new ActivityResponse(activity.getId(), activity.getDuration(), activity.getCaloriesBurned(), activity.getStartTime(), activity.getType(), activity.getAdditionalAttributes(), activity.getUser().getId(), activity.getCreatedAt(), activity.getUpdatedAt());
    }
}

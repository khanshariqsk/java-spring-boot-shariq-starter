package com.project.fitness.repository;

import com.project.fitness.entity.Recommendation;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RecommendationRepository extends JpaRepository<Recommendation, String> {

    // 🔹 Fetch all recommendations with User & Activity
    @Query("""
                select r from Recommendation r
                join fetch r.user
                join fetch r.activity
            """)
    List<Recommendation> findRecommendationsWithUserAndActivity();

    // 🔹 Fetch recommendations for a specific user (with User & Activity)
    @Query("""
                select r from Recommendation r
                join fetch r.user
                join fetch r.activity
                where r.user.id = :userId
            """)
    List<Recommendation> findRecommendationsWithUserAndActivityByUserId(String userId);

    // 🔹 Fetch recommendations for a specific activity (with User & Activity)
    @Query("""
                select r from Recommendation r
                join fetch r.user
                join fetch r.activity
                where r.activity.id = :activityId
            """)
    List<Recommendation> findRecommendationsWithUserAndActivityByActivityId(String activityId);

}
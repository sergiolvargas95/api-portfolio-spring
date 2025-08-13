package com.portfolio.api.admin.repositories;

import com.portfolio.api.admin.models.Education;
import com.portfolio.api.auth.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EducationRepository extends JpaRepository<Education, Integer> {
    List<Education> findByUser(User user);
    List<Education> findByUserId(int userId);
    
    @Query("SELECT e FROM Education e WHERE e.user.id = :userId ORDER BY e.startDate DESC")
    List<Education> findByUserIdOrderByStartDateDesc(@Param("userId") int userId);
}

package com.portfolio.api.admin.repositories;

import com.portfolio.api.admin.models.Project;
import com.portfolio.api.auth.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProjectRepository extends JpaRepository<Project, Integer> {
    List<Project> findByUser(User user);
    List<Project> findByUserId(int userId);
    
    @Query("SELECT p FROM Project p JOIN FETCH p.technologies WHERE p.user.id = :userId")
    List<Project> findByUserIdWithTechnologies(@Param("userId") int userId);
}

package com.portfolio.api.admin.repositories;

import com.portfolio.api.admin.models.Technology;
import com.portfolio.api.auth.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TechnologyRepository extends JpaRepository<Technology, Integer> {
    List<Technology> findByUser(User user);
    List<Technology> findByUserId(int userId);
    List<Technology> findByNameContainingIgnoreCase(String name);
}

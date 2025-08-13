package com.portfolio.api.admin.repositories;

import com.portfolio.api.admin.models.SocialNetwork;
import com.portfolio.api.auth.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SocialNetworkRepository extends JpaRepository<SocialNetwork, Integer> {
    List<SocialNetwork> findByUser(User user);
    List<SocialNetwork> findByUserId(int userId);
    List<SocialNetwork> findByNameContainingIgnoreCase(String name);
}

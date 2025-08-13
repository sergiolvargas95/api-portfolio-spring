package com.portfolio.api.admin.repositories;

import com.portfolio.api.admin.models.PersonalInfo;
import com.portfolio.api.auth.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PersonalInfoRepository extends JpaRepository<PersonalInfo, Integer> {
    Optional<PersonalInfo> findByUser(User user);
    Optional<PersonalInfo> findByUserId(int userId);
}

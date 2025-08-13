package com.portfolio.api.admin.repositories;

import com.portfolio.api.admin.models.ContactInfo;
import com.portfolio.api.auth.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ContactInfoRepository extends JpaRepository<ContactInfo, Integer> {
    Optional<ContactInfo> findByUser(User user);
    Optional<ContactInfo> findByUserId(int userId);
}

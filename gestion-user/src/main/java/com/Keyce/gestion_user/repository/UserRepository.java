package com.Keyce.gestion_user.repository;

import com.Keyce.gestion_user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}

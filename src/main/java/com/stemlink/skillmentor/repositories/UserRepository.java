package com.stemlink.skillmentor.repositories;

import com.stemlink.skillmentor.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Long> {
}

package com.przemekb.springdatarest.repository;

import com.przemekb.springdatarest.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {

}

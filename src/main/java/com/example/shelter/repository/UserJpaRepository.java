package com.example.shelter.repository;
import com.example.shelter.model.User; import org.springframework.data.jpa.repository.JpaRepository;
public interface UserJpaRepository extends JpaRepository<User,Long> {}

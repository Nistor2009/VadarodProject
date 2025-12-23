package com.example.VadarodProject.repository;

import com.example.VadarodProject.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface UserRepository extends CrudRepository<User, Long> {
    Page<User> findAll(Pageable pageable);

    public Optional<User> findByUsername(String username);
}

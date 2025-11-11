package com.example.todo.repository;

import com.example.todo.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {
    List<Category> findByUserId(Long userId);
    
    Optional<Category> findByIdAndUserId(Long id, Long userId);
    
    boolean existsByNameAndUserId(String name, Long userId);
    
    boolean existsByNameAndUserIdAndIdNot(String name, Long userId, Long id);
    
    @Query("SELECT COUNT(t) FROM Task t WHERE t.category.id = :categoryId")
    long countTasksByCategoryId(@Param("categoryId") Long categoryId);
}


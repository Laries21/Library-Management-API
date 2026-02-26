package com.Library_Management_API.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.Library_Management_API.entity.Category;
import java.util.Optional;

public interface CategoryRepository extends JpaRepository<Category, Long> {

    Optional<Category> findByName(String name);

}

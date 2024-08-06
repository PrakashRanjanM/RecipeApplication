package com.epam.recipe_service.repository;

import com.epam.recipe_service.entity.Recipe;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RecipeRepository extends JpaRepository<Recipe, Integer> {
    @Query("SELECT r FROM Recipe r WHERE r.preparationTime <= :preparationTime")
    List<Recipe> findWithPreparationTimeLessThanEqual(@Param("preparationTime") int preparationTime);
    List<Recipe> findByNameContainingIgnoreCase(String name);
    List<Recipe> findByCategory(String category);
    List<Recipe> findByTag(String tag);


}

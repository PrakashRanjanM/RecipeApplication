package com.epam.recipe_service.repository;

import com.epam.recipe_service.entity.Recipe;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RecipeRepository extends JpaRepository<Recipe, Integer> {
    List<Recipe> findByName(String name);
    List<Recipe> findByPreparationTime(int preparationTime);
    List<Recipe> findByCategory(String category);
    List<Recipe> findByTag(String tag);

}

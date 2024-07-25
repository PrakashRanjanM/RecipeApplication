package com.epam.recipe_service.repository;

import com.epam.recipe_service.entity.Recipe;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RecipeRepository extends JpaRepository<Recipe, Integer> {
<<<<<<< HEAD
    List<Recipe> findByName(String name);
    List<Recipe> findByPreparationTime(int preparationTime);
=======
>>>>>>> 4e05a88 (did some refactoring)
    List<Recipe> findByCategory(String category);
}

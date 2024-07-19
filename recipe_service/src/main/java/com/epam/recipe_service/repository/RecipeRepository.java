package com.epam.recipe_service.repository;
<<<<<<< HEAD


import com.epam.recipe_service.entity.Recipe;
=======
import com.epam.recipe_service.entity.RecipeEntity;
>>>>>>> 2b0f9e8 (changed naming convention of test cases appropriately and created service and repository methods for GET API)
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

<<<<<<< HEAD

@Repository
public interface RecipeRepository extends JpaRepository<Recipe, Integer> {
    List<Recipe> findByName(String name);
    List<Recipe> findByPreparationTime(int preparationTime);
    List<Recipe> findByCategory(String category);
}

=======
@Repository
public interface RecipeRepository extends JpaRepository<RecipeEntity, Integer> {

    List<RecipeEntity> findByCategory(String category);
}
>>>>>>> 2b0f9e8 (changed naming convention of test cases appropriately and created service and repository methods for GET API)

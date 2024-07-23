package com.epam.recipe_service.repository;


import com.epam.recipe_service.entity.RecipeEntity;
=======
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.epam.recipe_service.entity.Recipe;

import java.util.List;


@Repository
public interface RecipeRepository extends JpaRepository<RecipeEntity, Integer> {
    List<RecipeEntity> findByName(String name);
    List<RecipeEntity> findByPreparationTime(int preparationTime);



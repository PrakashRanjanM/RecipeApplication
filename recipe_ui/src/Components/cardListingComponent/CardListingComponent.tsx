import React, { useEffect, useState } from 'react';
import { useAppDispatch, useAppSelector } from '../../hooks'; 
import { getRecipes } from '../../store/recipes/RecipesSlice';
import { CardComponent } from '../cardComponent/CardComponent';
import './CardListingStyle.css';

export const CardListingComponent = () => {
  const dispatch = useAppDispatch();
  const { recipes, status } = useAppSelector((state) => state.recipes);
  const [currentPage, setCurrentPage] = useState(1);
  const [itemsPerPage] = useState(6);

  useEffect(() => {
    dispatch(getRecipes());
  }, [dispatch]);
  
  const totalPages = Math.ceil(recipes?.length / itemsPerPage);
  const indexOfLastItem = currentPage * itemsPerPage;
  const indexOfFirstItem = indexOfLastItem - itemsPerPage;
  const currentRecipes = recipes.slice(indexOfFirstItem, indexOfLastItem);

  const pageNumbers = [];
  for (let i = 1; i <= totalPages; i++) {
    pageNumbers.push(i);
  }

  if (status === 'loading') return <p>Loading...</p>;
  if (status === 'failed') return <p>Failed to load recipes.</p>;

  return (
    <section>
      <div className="card-grid">
        {currentRecipes.map((recipe) => (
          <CardComponent key={recipe.id} recipe={recipe} />
        ))}
      </div>
      <div className="pagination">
        {pageNumbers.map(number => (
          <button key={number} onClick={() => setCurrentPage(number)} className={currentPage === number ? 'active' : ''}>
            {number}
          </button>
        ))}
      </div>
    </section>
  );
};
import React, { useEffect, useState } from 'react';
import { useAppDispatch, useAppSelector } from '../../hooks'; 
import { getRecipes } from '../../store/recipes/RecipesSlice';
import { CardComponent } from '../cardComponent/CardComponent';
import { MdSearchOff } from 'react-icons/md';
import './CardListingStyle.css';

export const CardListingComponent = () => {
  const dispatch = useAppDispatch();
  const { recipes, status } = useAppSelector((state) => state.recipes);
  const { results: searchResults, status: searchStatus } = useAppSelector((state) => state.search);

  const [currentPage, setCurrentPage] = useState(1);
  const itemsPerPage = 6;

  useEffect(() => {
    if (searchResults.length === 0) {
      dispatch(getRecipes());
    }  
  }, [dispatch, searchResults]);
  
  const currentRecipes = searchResults.length > 0 ? searchResults : recipes.slice((currentPage - 1) * itemsPerPage, currentPage * itemsPerPage);
  const totalPages = Math.ceil((searchResults.length > 0 ? searchResults.length : recipes.length) / itemsPerPage);
  
  if ((status === 'loading' || searchStatus === 'loading') && searchResults.length === 0) {
    return <p>Loading...</p>;
  }

  if (status === 'failed' || searchStatus === 'failed') {
    return <p>Failed to load recipes.</p>;
  }

  return (
    <section>
      {searchStatus === "succeeded" && searchResults.length === 0 ? (
         <div className="no-results">
         <MdSearchOff className="no-results-icon" />
         <p>No results found for your search.</p>
       </div>
      ) : (
        <>
          <div className="card-grid">
            {currentRecipes.map((recipe) => (
              <CardComponent key={recipe.id} recipe={recipe} />
            ))}
          </div>
          {(totalPages > 1 && searchResults.length === 0) && (
            <div className="pagination">
              {Array.from({ length: totalPages }, (_, idx) => (
                <button
                  key={idx}
                  onClick={() => setCurrentPage(idx + 1)}
                  className={currentPage === idx + 1 ? 'active' : ''}
                >
                  {idx + 1}
                </button>
              ))}
            </div>
          )}
        </>
      )}
    </section>
  );
};
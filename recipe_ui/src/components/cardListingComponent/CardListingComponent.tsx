import React, { useEffect, useState } from 'react';
import { useAppDispatch, useAppSelector } from '../../hooks';
import { getRecipes } from '../../store/recipes/recipesSlice';
import { CardComponent } from '../cardComponent/CardComponent';
import { MdSearchOff } from 'react-icons/md';
import ReactPaginate from 'react-paginate';
import './CardListingStyle.css';

export const CardListingComponent = () => {
  const dispatch = useAppDispatch();
  const { recipes, status } = useAppSelector((state) => state.recipes);
  const { results: searchResults, status: searchStatus } = useAppSelector((state) => state.search);

  const [currentPage, setCurrentPage] = useState(1);
  const itemsPerPage = 6;
  useEffect(() => {
    if (searchResults.length === 0 && recipes.length === 0 && status !== 'loading') {
      dispatch(getRecipes());
    }
  }, [dispatch, searchResults, recipes.length, status]);
  useEffect(() => {
    setCurrentPage(1);
  }, [searchResults]);

  const currentRecipes = searchResults.length > 0 ? searchResults : recipes.slice((currentPage - 1) * itemsPerPage, currentPage * itemsPerPage);
  const totalPages = Math.ceil((searchResults.length > 0 ? searchResults.length : recipes.length) / itemsPerPage);

  const handlePageClick = (selectedItem: { selected: number; }) => {
    setCurrentPage(selectedItem.selected + 1);
  };



  if (status === 'loading' || searchStatus === 'loading') {
    return <p>Loading...</p>;
  }
  if (status === 'failed' || searchStatus === 'failed') {
    return (
      <section>
        <div className="no-results">
          <MdSearchOff className="no-results-icon" />
          <p>No results found for your search..</p> 
        </div>
      </section>
    );
  }

  if (searchStatus === "succeeded" && searchResults.length === 0) {
    return (
      <section>
        <div className="no-results">
          <MdSearchOff className="no-results-icon" />
          <p>No results found for your search.</p>
        </div>
      </section>
    );
  }

  return (
    <section>
      <div className="card-grid">
        {currentRecipes.map((recipe) => (
          <CardComponent key={recipe.id} recipe={recipe} />
        ))}
      </div>
      {totalPages > 1 && (
        <ReactPaginate
          previousLabel={'Previous'}
          nextLabel={'Next'}
          breakLabel={'...'}
          pageCount={totalPages}
          marginPagesDisplayed={2}
          pageRangeDisplayed={5}
          onPageChange={handlePageClick}
          containerClassName={'pagination'}
          activeClassName={'active'}
          forcePage={currentPage - 1}
        />
      )}
    </section>
  );
};
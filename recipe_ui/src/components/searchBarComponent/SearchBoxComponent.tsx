import React from 'react'
import { useState } from 'react';
import './SearchBox.css'
import { CiSearch } from "react-icons/ci";
import { useAppDispatch } from '../../hooks';
import { searchRecipes } from '../../store/recipes/SearchSlice';
import { getRecipes} from '../../store/recipes/recipesSlice';
import { clearSearchResults } from '../../store/recipes/SearchSlice';


export const SearchBoxComponent = () => {
    const[search, setSearch] = useState<string>('');
    const dispatch = useAppDispatch();

    const handleSearch = (e: React.FormEvent<HTMLFormElement>) => {
        e.preventDefault();
        if (search.trim() === '') {
            dispatch(clearSearchResults());
            dispatch(getRecipes());
        } else {
            dispatch(searchRecipes(search));
        }
    };
    const handleInputChange = (e: React.ChangeEvent<HTMLInputElement>) => {
        const newInput = e.target.value;
        if (/^[a-zA-Z0-9\s]*$/.test(newInput)) {
            setSearch(newInput);
        }
    }
      
  return (
     <div className='search'>
        <div className='search-content'>
        <CiSearch id='search-icon'/>
        <form onSubmit={handleSearch}>
        <input
            pattern="[A-Za-z0-9\s]*"
            placeholder="Type to search..." 
            className='content-field'
            value={search}
            onChange={handleInputChange}
        />
        <button type="submit" className='search-button'>Submit</button>
        </form>
        </div>
    </div>
  )
}

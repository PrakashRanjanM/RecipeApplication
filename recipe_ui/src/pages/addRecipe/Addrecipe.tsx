import './AddrecipeStyle.css';
import React, { useState } from 'react';

export const AddRecipe = () => {
  const [name, setName] = useState('');
  const [description, setDescription] = useState('');
  const [category, setCategory] = useState('');
  const [ingredients, setIngredients] = useState('');
  const [prepTime, setPrepTime] = useState('');
  const [tag, setTag] = useState('');

  const categories = [
    "American",
    "Italian",
    "French",
    "Chinese",
    "Japanese",
    "Indian",
    "Mexican",
    "Mediterranean",
    "Middle Eastern",
    "African",
    "South American",
    "Caribbean"
  ];
  const handleSubmit =async (event: React.FormEvent<HTMLFormElement>) => {
    event.preventDefault();
    const ingredientsArray = ingredients.split(',').map(ingredient => ingredient.trim());

    const recipeData = {
      name,
      description,
      category,
      ingredients: ingredientsArray,
      preparationTime: parseInt(prepTime),
      tag,
    };

    try {
      const res = await fetch('http://localhost:8080/recipes', {
        method: 'POST',
        headers: {
          'Content-Type': 'application/json',
        },
        body: JSON.stringify(recipeData),
      });

      if (!res.ok) {
        throw new Error('Failed to submit recipe');
      }

      setName('');
      setDescription('');
      setCategory('');
      setIngredients('');
      setPrepTime('');

      alert('Recipe submitted successfully!');
    } catch (error) {
      alert('Error submitting recipe. Please try again.');
    }
    
  };
  return (
    <section className="form-container">
      <form className="form" onSubmit={handleSubmit}>
        <h1 className="recipe-name">Add your Recipe</h1>
       
        <input className='input-box'
          value={name}
          onChange={e => {
          const regex = /^[A-Za-z0-9 ]+$/
          const value = e.target.value;
          if (value === '' || regex.test(value)) {
            setName(value);
          }
        }}
          type="text" placeholder="Recipe Name*"
          required
          minLength={3}
          maxLength={50}
        />

        <textarea 
          value={description}
          onChange={e => setDescription(e.target.value)}
          placeholder="Description*"
          required minLength={10}
          maxLength={5000}
          style={{resize: 'none'}}
        />

        <select 
          value={category}
          onChange={e => setCategory(e.target.value)}
          required

        >
        <option value="" >Select Category</option>
        {categories.map(c => <option key={c} value={c}>{c}</option>)}
        </select>

        <textarea 
          value={ingredients}
          onChange={e => setIngredients(e.target.value)}
          placeholder="Ingredients seperated by comma*"
          required minLength={5}
          style={{resize: 'none'}}
        />
          <input 
            type="number"
            value={prepTime}
            onChange={e => {
              const value = e.target.value;
              if (value === '' || (Number(value) > 0 && Number(value) <= 2160))  {
                setPrepTime(value);
              }
            }}
            placeholder="Enter the preparation time in minutes*"
            required 
            title="Preparation time must be between 5 and 2160 minutes"
        />
          <select 
              className='meal-type'
              value={tag}
              onChange={e => setTag(e.target.value)}
              required
          >
              <option value="">Select Meal Type</option>
              <option value="Vegetarian">Vegetarian</option>
              <option value="Non-Vegetarian">Non-Vegetarian</option>
          </select>
        <button type="submit">Submit</button>
      </form>
    </section>
  )
}

import './AddrecipeStyle.css';
import React, { useState } from 'react';
import request from 'superagent';
import { toast, ToastContainer } from 'react-toastify';
import 'react-toastify/dist/ReactToastify.css';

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
    const token = sessionStorage.getItem('jwtToken');
    const baseUrl = process.env.REACT_APP_API_URL|| 'http://localhost:8080';
    try {
      const response = await request
      .post(`${baseUrl}/recipes`)
      .send(recipeData)
      .set('Accept', 'application/json')
      .set('Authorization', `Bearer ${token}`)
      .set('Content-Type', 'application/json');
      setName('');
      setDescription('');
      setCategory('');
      setIngredients('');
      setPrepTime('');
      toast.success('Recipe submitted successfully!');
      toast.success(response.body.message);
    } catch (error) {
      toast.error('Error submitting recipe. Please try again.');
    }
    
  };
  return (
    <section className="form-container">
      <form className="form" onSubmit={handleSubmit}>
      <ToastContainer position="top-right" autoClose={5000} hideProgressBar={false} newestOnTop={false} closeOnClick rtl={false} pauseOnFocusLoss draggable pauseOnHover />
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
            <input
              type="file"
              accept="image/*"
              id="recipe-image"
              name="recipeImage"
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

import './AddrecipeStyle.css';
import React, { useState } from 'react';


export const Addrecipe = () => {
  const [name, setName] = useState('');
  const [description, setDescription] = useState('');
  const [category, setCategory] = useState('');
  const [ingredients, setIngredients] = useState('');
  const [prepTime, setPrepTime] = useState('');
  const [servingSize, setServingSize] = useState('');
  const [image, setImage] = useState<File | null>(null);

  const categories = ['Dessert', 'Main Course', 'Appetizer', 'Beverage'];
  const handleSubmit = (event: React.FormEvent<HTMLFormElement>) => {
    event.preventDefault();
    console.log({ name, description, category, ingredients, prepTime, servingSize, image });
  };
  return (
    <section className="form-container">
      <form className="form">
        <h1 className="form-title">Add Recipe</h1>
        <input className='input-box'
          value={name}
          onChange={e => setName(e.target.value)}
          type="text" placeholder="Recipe Title"
          required minLength={3}
        />

        <textarea 
          value={description}
          onChange={e => setDescription(e.target.value)}
          placeholder="Description"
          required minLength={10}
        />

        <select 
          value={category}
          onChange={e => setCategory(e.target.value)}
          required
        >
        <option value="">Select Category</option>
        {categories.map(c => <option key={c} value={c}>{c}</option>)}
        </select>

        <textarea 
          value={ingredients}
          onChange={e => setIngredients(e.target.value)}
          placeholder="Ingredients"
          required minLength={5}
        />

          <input 
          value={prepTime}
          onChange={e => setPrepTime(e.target.value)}
          type="number" placeholder="Preparation Time in minutes"
          required
        />

        <input 
          value={servingSize}
          onChange={e => setServingSize(e.target.value)}
          type="text" placeholder="Serving Size"
          required
        />
        <input 
          onChange={e => setImage(e.target.files![0])}
          type="file" 
          accept="image/*"
          required
        />
        <button type="submit">Submit</button>
      </form>
    </section>
  )
}

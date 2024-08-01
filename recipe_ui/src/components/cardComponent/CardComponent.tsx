import "./CardComponentStyle.css";
import Recipe from "../../assets/Recipe.jpg";
type RecipeProps = {
    recipe: {
      id: number;
      name: string;
      description: string;
      preparationTime: number;
      image?: string;
    };
  };
export const CardComponent = ({ recipe }:RecipeProps) => {
    const name = recipe.name.length > 20 ? recipe.name.substring(0, 20) + "..." : recipe.name;
    const description = recipe.description.length > 100 ? recipe.description.substring(0, 80) + "..." : recipe.description;
  return (
    <div className="card">
        <div className="photo-container">
            <img src={Recipe || 'placeholder.jpg'} alt={recipe.name} className="recipe-image"/>
        </div>
        <div className="card-content">
            <div className="card-title">
                <h2>{name}</h2>
            </div>
            <div className="card-description">
                <p>{description}</p>
            </div>
            <div className="preparation-time">
                <p>{recipe.preparationTime} min</p>
            </div>   
        </div>
    </div>
  )
}
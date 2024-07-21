import "./CardComponentStyle.css"
import pasta from "../../assets/pasta.jpg"
export const CardComponent = () => {
  return (
    <div className="card">
        <div className="photo-container">
            <img src={pasta} alt="Recipe photo" className="recipe-image"/>
        </div>
        <div className="card-content">
            <div className="card-title">
                <h2>Recipe Name</h2>
            </div>
            <div className="card-description">
                <p>Recipe Description</p>
            </div>
            <div className="preparation-time">
                <p>Preparation Time</p>
            </div>
            
        </div>
        
    </div>
  )
}

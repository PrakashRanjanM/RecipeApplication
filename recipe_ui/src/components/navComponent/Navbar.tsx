import "./NavBarStyle.css";
import icon from "../../assets/icon1.jpg";
import { NavLink } from "react-router-dom";
import { useAppSelector } from '../../hooks'

export const NavBar: React.FC = () => {
  const isAuthenticated = useAppSelector(state => state.auth.tokenData !== null);
  return (
    <nav className="navbar">
      <div className="navbar-container">
        <div className="navbar-content">
          <NavLink className="navbar-logo" to="/">
            <img
              className="navbar-logo-image"
              src={icon}
              alt="Recipe logo"
            />
            </NavLink>
            <div className="navbar-links">
              <div className="navbar-link-list">
              <NavLink to="/" className="navbar-link">Home</NavLink>
              <NavLink to="/add-recipe" className="navbar-link">Add recipe</NavLink>
              {!isAuthenticated && (
                <>
                  <NavLink to="/login" className="navbar-link">Login</NavLink>
                  <NavLink to="/user-registration" className="navbar-link">SignUp</NavLink>
                </>
              )}
            </div>
          </div>
        </div>
      </div>
    </nav>
  );
};
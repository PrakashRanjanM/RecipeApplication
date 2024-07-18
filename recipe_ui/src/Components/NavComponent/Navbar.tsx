import * as React from "react";
import "./Navbar.css";
import icon from "../../assets/icon1.jpg";
import { NavLink } from "react-router-dom";

// const icon = require("../../images/icon1.jpg")

export const Navbar: React.FC = () => {
  return (
    <nav className="navbar">
      <div className="navbar-container">
        <div className="navbar-content">
          <NavLink className="navbar-logo" to="/index.html">
            <img
              className="navbar-logo-image"
              src={icon}
              alt="Recipe logo"
            />
            </NavLink>
            {/* <span className="navbar-title">Hello</span> */}
         
          <div className="navbar-links">
            <div className="navbar-link-list">
              <NavLink to="/" className="navbar-link">Home</NavLink>
              <NavLink to="/add-recipe" className="navbar-link">Add recipe</NavLink>
              <NavLink to="/add-job.html" className="navbar-link active">Login</NavLink>
              <NavLink to="/add-job.html" className="navbar-link active">Sigup</NavLink>
            </div>
          </div>
        </div>
      </div>
    </nav>
  );
};
import React from "react";
import "./WelcomeBanner.css";

interface WelcomeProps {
  title?: string;
  subtitle?: string;
}

export const WelcomeBanner: React.FC<WelcomeProps> = ({ title = "World of Recipes", subtitle = "Find the Perfect recipe you want to Taste" }) => {
  return (
    <section className="bgWelcome" role="banner">
      <div className="container">
        <div className="textContent">
          <h1 className="title">
            {title}
          </h1>  
          <p className="subtitle">
            {subtitle}
          </p>   
        </div>
      </div>
    </section>
  );
};

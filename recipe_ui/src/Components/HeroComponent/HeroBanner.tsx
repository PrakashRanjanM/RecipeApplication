import React from "react";
import "./HeroBanner.css";

interface HeroProps {
  title?: string;
  subtitle?: string;
}

export const Hero: React.FC<HeroProps> = ({ title = "World of Recipes", subtitle = "Find the Perfect recipe you want to Taste" }) => {
  return (
    <section className="bgHero">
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

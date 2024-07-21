import React from "react";
import { render, screen } from "@testing-library/react";
import "@testing-library/jest-dom";
import { Hero } from "../HeroComponent/HeroBanner";

describe("Hero Component", () => {
  test("renders the provided title and subtitle", () => {
    const testTitle = "Test Title";
    const testSubtitle = "Test Subtitle";

    render(<Hero title={testTitle} subtitle={testSubtitle} />);

    expect(screen.getByText(testTitle)).toBeInTheDocument();
    expect(screen.getByText(testSubtitle)).toBeInTheDocument();
  });

  test("renders default title and subtitle when none are provided", () => {
    render(<Hero />);

    expect(screen.getByText("World of Recipes")).toBeInTheDocument();
    expect(screen.getByText("Find the Perfect recipe you want to Taste")).toBeInTheDocument();
  });
});
import {Hero} from "../Components/HeroComponent/HeroBanner";
import {CardComponent} from "../Components/CardComponent/CardComponent" 
export const HomePage = () => {
  return (
      <>
          <Hero/>
          <div style={{ display: "flex" }}>
              <CardComponent/>
              <CardComponent/>
          </div>
      </>
  )
}

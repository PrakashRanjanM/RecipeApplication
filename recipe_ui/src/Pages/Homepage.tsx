import { WelcomeBanner } from "../components/welcomeBannerComponent/WelcomeBanner"
import {CardListingComponent} from "../components/cardListingComponent/CardListingComponent" 
export const HomePage = () => {
  return (
      <> 
        <WelcomeBanner/>
        <CardListingComponent/>
      </>
  )
}

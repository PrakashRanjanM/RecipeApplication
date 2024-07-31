import { WelcomeBanner } from "../components/welcomeBannerComponent/WelcomeBanner"
import {CardListingComponent} from "../components/cardListingComponent/CardListingComponent" 
import { SearchBoxComponent } from "../components/searchBarComponent/SearchBoxComponent"
export const HomePage = () => {
  return (
      <> 
        <WelcomeBanner/>
        <SearchBoxComponent/>
        <CardListingComponent/>
      </>
  )
}

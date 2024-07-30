import { WelcomeBanner } from "../components/welcomeBannerComponent/WelcomeBanner"
import {CardListingComponent} from "../components/cardListingComponent/CardListingComponent" 
import { SearchBoxComponent } from "../components/searchBarComponent/SearchBoxComponent"
export const HomePage = () => {
  return (
      <> 
        <WelcomeBanner/>
        {/* <div style={{ 
            display: 'flex',
            justifyContent: 'center',
            alignItems: 'center',
            border: 'solid 2px red'
        }}> */}
        <SearchBoxComponent/>
        <CardListingComponent/>
      </>
  )
}

import './CardListingStyle.css';
import { CardComponent } from '../cardComponent/CardComponent';
export const CardListingComponent = () => {
  return (
    <section className="card-grid">
            <CardComponent />
            <CardComponent />
            <CardComponent />
    </section>
            )
}

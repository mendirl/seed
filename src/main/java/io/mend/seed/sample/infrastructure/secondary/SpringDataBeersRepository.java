package io.mend.seed.sample.infrastructure.secondary;

import java.util.Optional;
import org.springframework.stereotype.Repository;
import io.mend.seed.sample.domain.BeerId;
import io.mend.seed.sample.domain.beer.Beer;
import io.mend.seed.sample.domain.beer.BeerSellingState;
import io.mend.seed.sample.domain.beer.Beers;
import io.mend.seed.sample.domain.beer.BeersRepository;
import io.mend.seed.shared.error.domain.Assert;

@Repository
class SpringDataBeersRepository implements BeersRepository {

  private final JpaBeersRepository beers;

  public SpringDataBeersRepository(JpaBeersRepository beers) {
    this.beers = beers;
  }

  @Override
  public void save(Beer beer) {
    Assert.notNull("beer", beer);

    beers.save(BeerEntity.from(beer));
  }

  @Override
  public Beers catalog() {
    return new Beers(beers.findBySellingState(BeerSellingState.SOLD).stream().map(BeerEntity::toDomain).toList());
  }

  @Override
  public Optional<Beer> get(BeerId beer) {
    Assert.notNull("beer", beer);

    return beers.findById(beer.get()).map(BeerEntity::toDomain);
  }
}

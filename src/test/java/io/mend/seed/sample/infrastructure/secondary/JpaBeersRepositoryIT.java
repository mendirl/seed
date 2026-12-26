package io.mend.seed.sample.infrastructure.secondary;

import static org.assertj.core.api.Assertions.*;
import static io.mend.seed.sample.domain.BeersIdentityFixture.*;
import static io.mend.seed.sample.domain.beer.BeersFixture.*;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import io.mend.seed.IntegrationTest;

@Transactional
@IntegrationTest
class JpaBeersRepositoryIT {

  @Autowired
  private JpaBeersRepository beers;

  @Test
  void shouldSaveAndGetBeer() {
    beers.saveAndFlush(BeerEntity.from(beer()));

    assertThat(beers.findById(cloackOfFeathersId().get()).orElseThrow().toDomain()).usingRecursiveComparison().isEqualTo(beer());
  }
}

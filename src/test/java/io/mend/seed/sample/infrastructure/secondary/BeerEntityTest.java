package io.mend.seed.sample.infrastructure.secondary;

import static org.assertj.core.api.Assertions.*;
import static io.mend.seed.sample.domain.beer.BeersFixture.*;

import org.junit.jupiter.api.Test;
import io.mend.seed.UnitTest;

@UnitTest
class BeerEntityTest {

  @Test
  void shouldConvertFromAndToDomain() {
    assertThat(BeerEntity.from(beer()).toDomain()).usingRecursiveComparison().isEqualTo(beer());
  }
}

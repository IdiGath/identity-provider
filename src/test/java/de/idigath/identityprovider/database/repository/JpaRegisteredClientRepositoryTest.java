package de.idigath.identityprovider.database.repository;

import static org.assertj.core.api.Assertions.*;

import org.apache.commons.lang3.NotImplementedException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.annotation.DirtiesContext.ClassMode;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest
@Transactional
@ActiveProfiles("test")
@DirtiesContext(classMode = ClassMode.AFTER_EACH_TEST_METHOD)
class JpaRegisteredClientRepositoryTest {

  @Autowired private JpaRegisteredClientRepository jpaRegisteredClientRepository;

  @Test
  void findByClientId_dummyValue_throwNotImplementedException() {

    Throwable thrownException =
        catchThrowable(() -> jpaRegisteredClientRepository.findById("non-existent-id"));
    assertThat(thrownException)
        .isInstanceOf(NotImplementedException.class)
        .hasMessageContaining(
            "Unimplemented method 'findById' the search is only possible with clientId");
  }

  @Test
  void save_dummyValue_doNothing() {

    assertThatNoException().isThrownBy(() -> jpaRegisteredClientRepository.save(null));
  }
}
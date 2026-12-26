package de.idigath.identityprovider.security;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.annotation.DirtiesContext.ClassMode;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest
@ActiveProfiles("test")
@DirtiesContext(classMode = ClassMode.AFTER_EACH_TEST_METHOD)
class ProviderPasswordEncoderTest {

  @Test
  void encode_samePassword_returnsDifferentHashes() {
    // given
    var classUnderTest = new ProviderPasswordEncoder();
    var testString = "secret";
    // when

    var firstEncode = classUnderTest.encode(testString);
    var secondEncode = classUnderTest.encode(testString);

    // then
    assertThat(firstEncode.chars()).isNotEqualTo(secondEncode.chars());
    assertTrue(classUnderTest.matches(testString, firstEncode));
    assertTrue(classUnderTest.matches(testString, secondEncode));
  }
}

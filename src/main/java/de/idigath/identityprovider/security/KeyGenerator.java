package de.idigath.identityprovider.security;

import java.io.FileWriter;
import java.io.IOException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import org.bouncycastle.util.io.pem.PemObject;
import org.bouncycastle.util.io.pem.PemWriter;

public class KeyGenerator {

  private KeyGenerator() {}

  public static KeyPair generateRsaKey() {
    KeyPair keyPair;
    try {
      KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA");
      keyPairGenerator.initialize(2048);
      keyPair = keyPairGenerator.generateKeyPair();
      writeKeyPairIntoFile(keyPair);
    } catch (Exception ex) {
      throw new IllegalStateException(ex);
    }
    return keyPair;
  }

  private static void writeKeyPairIntoFile(KeyPair keyPair) throws IOException {
    try (PemWriter writer = new PemWriter(new FileWriter("private.pem"))) {
      writer.writeObject(new PemObject("PRIVATE KEY", keyPair.getPrivate().getEncoded()));
    }

    try (PemWriter writer = new PemWriter(new FileWriter("public.pem"))) {
      writer.writeObject(new PemObject("PUBLIC KEY", keyPair.getPublic().getEncoded()));
    }
  }
}

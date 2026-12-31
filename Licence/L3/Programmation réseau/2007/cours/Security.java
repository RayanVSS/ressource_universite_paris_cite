import java.security.*;
import java.security.spec.*;
import javax.crypto.*;
import javax.crypto.spec.*;
import java.util.*;
import java.io.*;

public class Security {
    public static void main(String[] args) throws Exception {

        MessageDigest md = MessageDigest.getInstance("SHA-1");
        byte[] data = {'t','o','t','o'};

        byte[] digest = md.digest(data);
        System.out.println(digest.length); // 20

        SecureRandom sr = SecureRandom.getInstance("SHA1PRNG");
        byte[] random = new byte[20];
        sr.nextBytes(random);

        KeyPairGenerator dsagenerator = KeyPairGenerator.getInstance("DSA");
        dsagenerator.initialize(1024);
        KeyPair dsapair = dsagenerator.generateKeyPair();
        
        Signature s = Signature.getInstance("DSA");
        s.initSign(dsapair.getPrivate());
        s.update(data);
        byte[] sign = s.sign();
        System.out.println(sign.length); // 47

        Signature v = Signature.getInstance("DSA");
        s.initVerify(dsapair.getPublic());
        s.update(data);
        System.out.println(s.verify(sign)); // true

        SecretKey sk = (KeyGenerator.getInstance("AES")).generateKey();
        // on peut aussi utiliser "DESede" au lieu de "AES"

        Cipher cphr1 = Cipher.getInstance("AES");
        cphr1.init(Cipher.ENCRYPT_MODE, sk);
        byte[] ciphertext1 = cphr1.doFinal(data);
        cphr1.init(Cipher.DECRYPT_MODE, sk);
        byte[] cleartext1 = cphr1.doFinal(ciphertext1);
        System.out.println(new String(data));
        System.out.println(new String(cleartext1));

        KeyPairGenerator rsagenerator = KeyPairGenerator.getInstance("DES");
        rsagenerator.initialize(1024);
        KeyPair rsapair = rsagenerator.generateKeyPair();
        
        Cipher cphr2 = Cipher.getInstance("DES");
        cphr2.init(Cipher.ENCRYPT_MODE, rsapair.getPublic());
        byte[] ciphertext2 = cphr2.doFinal(data);
        cphr2.init(Cipher.DECRYPT_MODE, rsapair.getPrivate());
        byte[] cleartext2 = cphr2.doFinal(ciphertext2);
        System.out.println(new String(data));
        System.out.println(new String(cleartext2));

        KeyStore ks = KeyStore.getInstance(KeyStore.getDefaultType());

        byte[] encoded = sk.getEncoded();
        SecretKeySpec spec = new SecretKeySpec(encoded, "AES");
        SecretKey sk2 = spec;
        System.out.println(Arrays.equals(sk2.getEncoded(),encoded));

        ObjectOutputStream out =
            new ObjectOutputStream(new FileOutputStream("/tmp/security.ser"));
        out.writeObject(rsapair);
        out.close();

        ObjectInputStream in =
            new ObjectInputStream(new FileInputStream("/tmp/security.ser"));
        KeyPair readpair = (KeyPair)in.readObject();
        in.close();
    }
}

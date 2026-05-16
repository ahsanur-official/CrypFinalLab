
import java.math.BigInteger;
import java.security.SecureRandom;
import java.util.Scanner;

public class RSA {

    private BigInteger n;
    private BigInteger d;
    private BigInteger e;
    private int bitlen = 1024;

    public RSA(int bits) {
        bitlen = bits;

        SecureRandom r = new SecureRandom();

        BigInteger p = new BigInteger(bitlen / 2, 100, r);
        BigInteger q = new BigInteger(bitlen / 2, 100, r);

        n = p.multiply(q);

        BigInteger m = (p.subtract(BigInteger.ONE)).multiply(q.subtract(BigInteger.ONE));

        e = new BigInteger("65537");
        while (m.gcd(e).intValue() > 1) {
            e = e.add(new BigInteger("2"));
        }

        d = e.modInverse(m);
    }

    public synchronized BigInteger encrypt(BigInteger message) {
        return message.modPow(e, n);
    }

    public synchronized BigInteger decrypt(BigInteger ciphertext) {
        return ciphertext.modPow(d, n);
    }

    public static void main(String[] args) {
        RSA rsa = new RSA(1024);
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Plain Text:");
        String text = sc.nextLine();

        BigInteger plaintext = new BigInteger(text.getBytes());
        BigInteger ciphertext = rsa.encrypt(plaintext);
        BigInteger decrypted = rsa.decrypt(ciphertext);

        System.out.println("Ciphertext: " + ciphertext);
        System.out.println("Decrypted String: " + new String(decrypted.toByteArray()));

        sc.close();
    }
}

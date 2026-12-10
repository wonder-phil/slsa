package code;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.HexFormat;

public class Sha256Example {
    public static void main(String[] args) throws Exception {
        String input = "Hello, World!";

        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        byte[] hashBytes = digest.digest(input.getBytes(StandardCharsets.UTF_8));

        // Convert bytes to hex (Java 17+)
        String hexHash = HexFormat.of().formatHex(hashBytes);
        System.out.println(hexHash);
    }

    public String encrypt(String plainText) throws Exception {
        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        byte[] hashBytes = digest.digest(plainText.getBytes(StandardCharsets.UTF_8));
        String hexHash = HexFormat.of().formatHex(hashBytes);
        
        return hexHash;
    }
}

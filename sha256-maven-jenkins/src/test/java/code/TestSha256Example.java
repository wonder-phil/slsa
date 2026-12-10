

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import code.Sha256Example;

class TestSha256Example {

    private Sha256Example service;

    @BeforeEach
    void setUp() {
        service = new Sha256Example();
    }

    @Test
    void testEncryptStandardString() throws Exception {
        String input = "hello world";
        String expected = "b94d27b9934d3e08a52e52d7da7dabfac484efe37a5380ee9088f7ace2efcde9";
        
        String actual = service.encrypt(input);
        
        assertEquals(expected, actual);
        assertEquals(64, actual.length(), "SHA-256 hex output should always be 64 characters");
    }

    @Test
    void testEncryptEmptyString() throws Exception {
        String expected = "e3b0c44298fc1c149afbf4c8996fb92427ae41e4649b934ca495991b7852b855";
        
        assertEquals(expected, service.encrypt(""));
    }

    @Test
    void testEncryptIsDeterministic() throws Exception {
        String input = "ConsistentInput123!";
        
        String firstHash = service.encrypt(input);
        String secondHash = service.encrypt(input);
        
        assertEquals(firstHash, secondHash);
    }

    @Test
    void testEncryptNullThrowsException() {
        assertThrows(NullPointerException.class, () -> {
            service.encrypt(null);
        });
    }
}

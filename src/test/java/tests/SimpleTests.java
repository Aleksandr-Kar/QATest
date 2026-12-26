package tests;

import org.junit.jupiter.api.*;

public class SimpleTests {

    @Test
    public void kiki() {
        int a = 2;
        int b = 4;
        Assertions.assertTrue(a < b); // УБЕРИ КОММЕНТАРИЙ
    }

    @Test
    public void pasi(){
        int b = 6;
        Assertions.assertEquals(b, b);
    }


    @Test
    public void kasi(){
        int b = 6;
        Assertions.assertEquals(b, b);
    }

}

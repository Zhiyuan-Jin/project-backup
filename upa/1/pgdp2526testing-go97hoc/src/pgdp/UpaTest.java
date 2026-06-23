package pgdp;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class UpaTest {
    // DO NOT MODIFY THIS FIELD
    protected Utils utils;
    protected Bag bag;

    @BeforeEach
    protected void setUp() {
        // DO NOT INITIALIZE YOUR OWN OBJECTS FOR TESTING; ONLY USE THIS!
        // DO NOT MODIFY THIS METHOD.
        // You can create more methods with the @BeforeEach annotation,
        // if you need to set up anything for your test cases.
        this.utils = new Utils();
        this.bag = new Bag();
    }

    @Test
    public void testUseless() {
        // Placeholder, feel free to remove
        assertTrue(true);
    }
@Test
    public void testGCD(){
        assertEquals(2,utils.gcd(8,2));
    assertEquals(2,utils.gcd(2,4));
}
@Test
public void  testArraySorting (){
    assertEquals(1,utils.sort(new int[]{1,4 ,2,3}));
    assertEquals(2,utils.sort(new int[]{5,6,6,4 ,2,3}));
    assertEquals(3,utils.sort(new int[]{5,6,6,4 ,6,3}));
    assertEquals(null,utils.sort(new int[]{}));
}


}

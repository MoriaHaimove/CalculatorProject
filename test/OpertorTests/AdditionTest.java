package OpertorTests;

import operations.Addition;
import org.junit.Test;

import static junit.framework.Assert.assertEquals;


public class AdditionTest {
    @Test
    public void addition() {
        Addition a = new Addition();
        assertEquals(4, a.operate(3,1));
    }
}

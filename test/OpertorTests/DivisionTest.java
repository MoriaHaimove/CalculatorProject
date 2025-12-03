package OpertorTests;


import operations.Division;
import org.junit.Test;

import static junit.framework.Assert.assertEquals;

public class DivisionTest {

    @Test
    public void Division() {
        Division a = new Division();
        assertEquals(5, a.operate(10,2));
    }
}

package OpertorTests;
import operations.Subtraction;
import org.junit.Test;
import static junit.framework.Assert.assertEquals;
public class SubtractionTest {
    @Test
    public void Subtraction() {
        Subtraction a = new Subtraction();
        assertEquals(8, a.operate(10,2));
    }
}

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class CalculatorTest {
    private static Calculator c;

    @BeforeAll
    static void setupBeforeClass() throws Exception {
        c = new Calculator();   // same object in every test
    }
    @BeforeEach
    void setUp() {
        c.clear();              // clear the calculator before every test
    }
    @Test
    void testClear() {
        System.out.println("Clear");
        c.clear();
        assertEquals(0, c.giveResult(), "Clearing was not successful");
    }
    @Test
    void testAdd() {
        System.out.println("Add");
        c.add(2);
        assertEquals(2, c.giveResult(), "Addition was not succesful");
        c.add(2);
        assertEquals(4, c.giveResult(), "Addition was not succesful");
    }
    @Test
    void testSub() {
            System.out.println("Sub");
    }
    @Test
    void testMul() {
        System.out.println("Mul");
    }
    @Test
    void testDiv() {
        System.out.println("Div");
    }
    @Test
    void testGetResult() {
    }
}
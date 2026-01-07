package Hello.Bank;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class AppTestClass {

    @Test
    void TestAddPositiveNumbers() {
        AddClass ad = new AddClass();
        int result = ad.add(5, 3);
        assertEquals(8, result);
    }

    @Test
    void TestAddWithNegativeNumbers() {
        AddClass ad = new AddClass();

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> ad.add(-5, 3)
        );

        assertEquals("Negative numbers not allowed", exception.getMessage());
    }
}
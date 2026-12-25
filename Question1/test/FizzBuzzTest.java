import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class FizzBuzzTest {

    @Test
    public void testLowerBoundary() {
        //Lower boundary: the minimum valid input.

        //Arrange
        int n=1;
        String expected="1";

        //Act
        String actual=FizzBuzz.fizzBuzz(n);

        //Assert
        assertEquals(expected, actual);
    }
}

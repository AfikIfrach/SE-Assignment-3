import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class FizzBuzzTest {

    @Test
    public void testLowerBoundary() {
        // Lower boundary: the minimum valid input.

        //Arrange
        int n = 1;
        String expected = "1";

        //Act
        String actual = FizzBuzz.fizzBuzz(n);

        //Assert
        assertEquals(expected, actual);
    }

    @Test
    public void testTwoNumbers() {
        // Checks two regular numbers separated by a comma.

        //Arrange
        int n = 2;
        String expected = "1,2";

        //Act
        String actual = FizzBuzz.fizzBuzz(n);

        //Assert
        assertEquals(expected, actual);
    }

    @Test
    public void testDivisibleByThree() {
        // Checks the first number divisible by 3.

        //Arrange
        int n = 3;
        String expected = "1,2,Fizz";

        //Act
        String actual = FizzBuzz.fizzBuzz(n);

        //Assert
        assertEquals(expected, actual);
    }

    @Test
    public void testFourNumbers() {
        // Checks a regular number following Fizz.

        //Arrange
        int n = 4;
        String expected = "1,2,Fizz,4";

        //Act
        String actual = FizzBuzz.fizzBuzz(n);

        //Assert
        assertEquals(expected, actual);
    }

    @Test
    public void testDivisibleByFive() {
        // Checks the first number divisible by 5.

        //Arrange
        int n = 5;
        String expected = "1,2,Fizz,4,Buzz";

        //Act
        String actual = FizzBuzz.fizzBuzz(n);

        //Assert
        assertEquals(expected, actual);
    }

    @Test
    public void testDivisibleByThreeAndFive() {
        // Checks the first number divisible by both 3 and 5.

        //Arrange
        int n = 15;
        String expected = "1,2,Fizz,4,Buzz,Fizz,7,8,Fizz,Buzz,11,Fizz,13,14,FizzBuzz";

        //Act
        String actual = FizzBuzz.fizzBuzz(n);

        //Assert
        assertEquals(expected, actual);

    }
}

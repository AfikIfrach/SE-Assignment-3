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

    @Test
    public void testUpperBoundary() {
        // Upper boundary: the maximum valid input.

        //Arrange
        int n = 100;
        String expected = "1,2,Fizz,4,Buzz,Fizz,7,8,Fizz,Buzz,11,Fizz,13,14,FizzBuzz,"
                + "16,17,Fizz,19,Buzz,Fizz,22,23,Fizz,Buzz,26,Fizz,28,29,FizzBuzz,"
                + "31,32,Fizz,34,Buzz,Fizz,37,38,Fizz,Buzz,41,Fizz,43,44,FizzBuzz,"
                + "46,47,Fizz,49,Buzz,Fizz,52,53,Fizz,Buzz,56,Fizz,58,59,FizzBuzz,"
                + "61,62,Fizz,64,Buzz,Fizz,67,68,Fizz,Buzz,71,Fizz,73,74,FizzBuzz,"
                + "76,77,Fizz,79,Buzz,Fizz,82,83,Fizz,Buzz,86,Fizz,88,89,FizzBuzz,"
                + "91,92,Fizz,94,Buzz,Fizz,97,98,Fizz,Buzz";

        //Act
        String actual = FizzBuzz.fizzBuzz(n);

        //Assert
        assertEquals(expected, actual);
    }
}

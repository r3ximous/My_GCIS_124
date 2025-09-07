package main.java.unit01;
import org.junit.jupiter.api.Test;
import org.junit.platform.commons.annotation.Testable; // Add this import statement
import static org.junit.jupiter.api.Assertions.assertEquals; // Add this import statement

@Testable
public class testing_Test {
    @Test
    public static void main(String[] args){
        //setup
        int a = 1;
        int b = 4;
        int expected = 3;

        //invoke
        int sum = a + b;

        //analyze
        assertEquals(expected, sum, "The sum of a and b should be 3");
    }
}

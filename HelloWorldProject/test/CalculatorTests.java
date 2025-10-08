import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class CalculatorTests {

    @Test
    public void addTest(){
        Calculator calculator = new Calculator();
        int result = calculator.addNumbers(3,2);
        Assertions.assertEquals(5,result);
    }

    @Test
    public void subTest(){
        Calculator calculator = new Calculator();
        int result = calculator.subNumbers(3,2);
        Assertions.assertEquals(1,result);
    }
}

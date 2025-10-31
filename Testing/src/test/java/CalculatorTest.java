import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class CalculatorTest {
    
    private Calculator calculator;
    
    @BeforeEach
    public void setUp() {
        calculator = new Calculator();
    }
    
    @Test
    public void testAdd_positiveNumbers_success() {
        // given:
        int a = 5;
        int b = 3;
        
        // when:
        int result = calculator.add(a, b);
        
        // then:
        Assertions.assertEquals(8, result);
    }
    
    @Test
    public void testAdd_negativeNumbers_success() {
        // given:
        int a = -5;
        int b = -3;
        
        // when:
        int result = calculator.add(a, b);
        
        // then:
        Assertions.assertEquals(-8, result);
    }
    
    @Test
    public void testSubtract_validArguments_success() {
        // given:
        int a = 10;
        int b = 4;
        
        // when:
        int result = calculator.subtract(a, b);
        
        // then:
        Assertions.assertEquals(6, result);
    }
    
    @Test
    public void testMultiply_positiveNumbers_success() {
        // given:
        int a = 7;
        int b = 6;
        
        // when:
        int result = calculator.multiply(a, b);
        
        // then:
        Assertions.assertEquals(42, result);
    }
    
    @Test
    public void testMultiply_byZero_success() {
        // given:
        int a = 7;
        int b = 0;
        
        // when:
        int result = calculator.multiply(a, b);
        
        // then:
        Assertions.assertEquals(0, result);
    }
    
    @Test
    public void testDivide_validArguments_success() {
        // given:
        int a = 10;
        int b = 4;
        
        // when:
        double result = calculator.divide(a, b);
        
        // then:
        Assertions.assertEquals(2.5, result);
    }
    
    @Test
    public void testDivide_byZero_throwsException() {
        // given:
        int a = 10;
        int b = 0;
        
        // when & then:
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            calculator.divide(a, b);
        });
    }
    
    @Test
    public void testIsEven_evenNumber_returnsTrue() {
        // given:
        int number = 8;
        
        // when:
        boolean result = calculator.isEven(number);
        
        // then:
        Assertions.assertTrue(result);
    }
    
    @Test
    public void testIsEven_oddNumber_returnsFalse() {
        // given:
        int number = 7;
        
        // when:
        boolean result = calculator.isEven(number);
        
        // then:
        Assertions.assertFalse(result);
    }
    
    @Test
    public void testPower_positiveExponent_success() {
        // given:
        int base = 2;
        int exponent = 3;
        
        // when:
        int result = calculator.power(base, exponent);
        
        // then:
        Assertions.assertEquals(8, result);
    }
    
    @Test
    public void testPower_exponentZero_returnsOne() {
        // given:
        int base = 5;
        int exponent = 0;
        
        // when:
        int result = calculator.power(base, exponent);
        
        // then:
        Assertions.assertEquals(1, result);
    }
    
    @Test
    public void testPower_negativeExponent_throwsException() {
        // given:
        int base = 2;
        int exponent = -1;
        
        // when & then:
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            calculator.power(base, exponent);
        });
    }
}
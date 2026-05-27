package btvn.it211_ss11_ex1;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import static org.assertj.core.api.Assertions.*;

class ShippingFeeCalculatorTest {

    private ShippingFeeCalculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new ShippingFeeCalculator();
    }

    // 1. <=1kg, khoảng cách <10km
    @Test
    void shouldCalculateFeeForWeightLessThanOneKg() {

        double result = calculator.calculateFee(1, 5);

        assertThat(result)
                .isEqualTo(50000);
    }

    // 2. >1kg số nguyên, khoảng cách 10-50km
    @Test
    void shouldCalculateFeeForIntegerWeight() {

        double result = calculator.calculateFee(3,20);

        // 50k +2*10k +20*5k
        assertThat(result)
                .isEqualTo(170000);
    }

    // 3. cân nặng số lẻ
    @Test
    void shouldCalculateFeeForDecimalWeight() {

        double result = calculator.calculateFee(1.5,60);

        // 50k +1*10k +60*4k
        assertThat(result)
                .isEqualTo(300000);
    }

    @Test
    void shouldCalculateFeeForAnotherDecimalWeight() {

        double result = calculator.calculateFee(2.3,55);

        //50k +2*10k +55*4k
        assertThat(result)
                .isEqualTo(290000);
    }

    @Test
    void shouldCalculateFeeAtBoundary49Km() {

        double result = calculator.calculateFee(1,49);

        assertThat(result)
                .isEqualTo(295000);
    }

    // 4. khoảng cách đúng 10km
    @Test
    void shouldCalculateFeeAtBoundary10Km() {

        double result = calculator.calculateFee(1,10);

        assertThat(result)
                .isEqualTo(100000);
    }

    // khoảng cách đúng 50km
    @Test
    void shouldCalculateFeeAtBoundary50Km() {

        double result = calculator.calculateFee(1,50);

        assertThat(result)
                .isEqualTo(250000);
    }

    // 5. dữ liệu không hợp lệ
    @Test
    void shouldThrowExceptionWhenWeightInvalid() {

        assertThatThrownBy(
                () -> calculator.calculateFee(0,10)
        )
                .isInstanceOf(
                        IllegalArgumentException.class)
                .hasMessage(
                        "Weight and distance must be positive"
                );
    }

    @Test
    void shouldThrowExceptionWhenDistanceInvalid() {

        assertThatThrownBy(
                () -> calculator.calculateFee(1,0)
        )
                .isInstanceOf(
                        IllegalArgumentException.class)
                .hasMessage(
                        "Weight and distance must be positive"
                );
    }
}

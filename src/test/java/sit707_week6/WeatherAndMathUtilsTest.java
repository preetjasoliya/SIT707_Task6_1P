package sit707_week6;

import org.junit.Assert;
import org.junit.Test;

public class WeatherAndMathUtilsTest {

    @Test
    public void testStudentIdentityIsProvided() {
        String studentId = "s224659226";
        Assert.assertNotNull("Student ID must not be null", studentId);
        Assert.assertFalse("Student ID must not be empty", studentId.trim().isEmpty());
    }

    @Test
    public void testStudentNameIsProvided() {
        String studentName = "Preet Jasoliya";
        Assert.assertNotNull("Student name must not be null", studentName);
        Assert.assertFalse("Student name must not be empty", studentName.trim().isEmpty());
    }

    @Test
    public void shouldReturnCancelForDangerousWindSpeed() {
        Assert.assertEquals("CANCEL", WeatherAndMathUtils.weatherAdvice(70.1, 1.0));
    }

    @Test
    public void shouldReturnCancelForDangerousRainfall() {
        Assert.assertEquals("CANCEL", WeatherAndMathUtils.weatherAdvice(20.0, 6.1));
    }

    @Test
    public void shouldReturnCancelForCombinedWindAndRainfallRisk() {
        Assert.assertEquals("CANCEL", WeatherAndMathUtils.weatherAdvice(45.1, 4.1));
    }

    @Test
    public void shouldReturnCancelAtExactDangerThresholdsBecauseCombinedRiskStillApplies() {
        Assert.assertEquals("CANCEL", WeatherAndMathUtils.weatherAdvice(70.0, 6.0));
    }

    @Test
    public void shouldReturnWarnForConcerningWindOnly() {
        Assert.assertEquals("WARN", WeatherAndMathUtils.weatherAdvice(45.1, 1.0));
    }

    @Test
    public void shouldReturnWarnForConcerningRainfallOnly() {
        Assert.assertEquals("WARN", WeatherAndMathUtils.weatherAdvice(20.0, 4.1));
    }

    @Test
    public void shouldReturnAllClearForSafeWeather() {
        Assert.assertEquals("ALL CLEAR", WeatherAndMathUtils.weatherAdvice(20.0, 1.0));
    }

    @Test
    public void shouldReturnAllClearAtExactConcernThresholds() {
        Assert.assertEquals("ALL CLEAR", WeatherAndMathUtils.weatherAdvice(45.0, 4.0));
    }

    @Test(expected = IllegalArgumentException.class)
    public void shouldThrowExceptionForNegativeWindSpeed() {
        WeatherAndMathUtils.weatherAdvice(-1.0, 2.0);
    }

    @Test(expected = IllegalArgumentException.class)
    public void shouldThrowExceptionForNegativeRainfall() {
        WeatherAndMathUtils.weatherAdvice(20.0, -1.0);
    }

    @Test
    public void shouldReturnTrueForEvenNumber() {
        Assert.assertTrue(WeatherAndMathUtils.isEven(4));
    }

    @Test
    public void shouldReturnFalseForOddNumber() {
        Assert.assertFalse(WeatherAndMathUtils.isEven(7));
    }

    @Test
    public void shouldReturnTrueForZeroBecauseZeroIsEven() {
        Assert.assertTrue(WeatherAndMathUtils.isEven(0));
    }

    @Test
    public void shouldReturnTrueForNegativeEvenNumber() {
        Assert.assertTrue(WeatherAndMathUtils.isEven(-8));
    }

    @Test
    public void shouldReturnFalseForNegativeOddNumber() {
        Assert.assertFalse(WeatherAndMathUtils.isEven(-9));
    }

    @Test
    public void shouldReturnFalseForOneBecauseOneIsNotPrime() {
        Assert.assertFalse(WeatherAndMathUtils.isPrime(1));
    }

    @Test
    public void shouldReturnFalseForZeroBecauseZeroIsNotPrime() {
        Assert.assertFalse(WeatherAndMathUtils.isPrime(0));
    }

    @Test
    public void shouldReturnFalseForNegativeNumberBecauseItIsNotPrime() {
        Assert.assertFalse(WeatherAndMathUtils.isPrime(-5));
    }

    @Test
    public void shouldReturnTrueForSmallPrimeNumber() {
        Assert.assertTrue(WeatherAndMathUtils.isPrime(2));
    }

    @Test
    public void shouldReturnTrueForPrimeNumber() {
        Assert.assertTrue(WeatherAndMathUtils.isPrime(7));
    }

    @Test
    public void shouldReturnFalseForNonPrimeNumber() {
        Assert.assertFalse(WeatherAndMathUtils.isPrime(8));
    }

    @Test
    public void shouldReturnFalseForLargeCompositeNumber() {
        Assert.assertFalse(WeatherAndMathUtils.isPrime(21));
    }
}
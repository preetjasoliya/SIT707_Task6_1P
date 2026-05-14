package sit707_week6;

import org.junit.Assert;
import org.junit.Test;

public class LoopCoverageUtilsTest {

    @Test
    public void shouldReturnZeroWhenSumLimitIsZero() {
        Assert.assertEquals(0, LoopCoverageUtils.sumNumbersUpTo(0));
    }

    @Test
    public void shouldReturnCorrectSumForOneIteration() {
        Assert.assertEquals(1, LoopCoverageUtils.sumNumbersUpTo(1));
    }

    @Test
    public void shouldReturnCorrectSumForMultipleIterations() {
        Assert.assertEquals(15, LoopCoverageUtils.sumNumbersUpTo(5));
    }

    @Test
    public void shouldReturnZeroEvenCountWhenLimitIsZero() {
        Assert.assertEquals(0, LoopCoverageUtils.countEvenNumbersUpTo(0));
    }

    @Test
    public void shouldReturnCorrectEvenCountForOddLimit() {
        Assert.assertEquals(2, LoopCoverageUtils.countEvenNumbersUpTo(5));
    }

    @Test
    public void shouldReturnCorrectEvenCountForEvenLimit() {
        Assert.assertEquals(3, LoopCoverageUtils.countEvenNumbersUpTo(6));
    }

    @Test
    public void shouldReturnZeroWhenArrayHasNoPositiveNumbers() {
        int[] values = {-3, -2, -1, 0};
        Assert.assertEquals(0, LoopCoverageUtils.countPositiveNumbers(values));
    }

    @Test
    public void shouldCountPositiveNumbersFromMixedArray() {
        int[] values = {-2, 0, 4, 7, -1};
        Assert.assertEquals(2, LoopCoverageUtils.countPositiveNumbers(values));
    }

    @Test
    public void shouldCountAllPositiveNumbers() {
        int[] values = {1, 2, 3};
        Assert.assertEquals(3, LoopCoverageUtils.countPositiveNumbers(values));
    }
}
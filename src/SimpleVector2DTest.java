import org.junit.Assert;
import org.junit.Test;

public class SimpleVector2DTest {
    private final double DELTA = 0.00001;

    @Test
    public void testInstantiate() {
        SimpleVector2D zero = (SimpleVector2D) SimpleVector2D.ZERO();
        SimpleVector2D a = new SimpleVector2D(1, 2);
        SimpleVector2D b = new SimpleVector2D("3, 4");

        Assert.assertEquals(3.0, b.getX(), DELTA);
        Assert.assertEquals(4.0, b.getY(), DELTA);
    }
}

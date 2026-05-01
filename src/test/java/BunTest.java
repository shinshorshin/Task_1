import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;
import praktikum.Bun;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

public class BunTest {

    @Test
    public void testConstructorAndGettersWithValidData() {
        String expectedName = "Классическая булочка";
        float expectedPrice = 50.5f;

        Bun bun = new Bun(expectedName, expectedPrice);

        assertEquals(expectedName, bun.getName());
        assertEquals(expectedPrice, bun.getPrice(), 0.001f);
    }

    @Test
    public void testGetName() {
        Bun bun = new Bun("Сладкая булочка", 75.0f);

        String name = bun.getName();

        assertEquals("Сладкая булочка", name);
    }

    @Test
    public void testGetPrice() {
        Bun bun = new Bun("Соленая булочка", 42.5f);

        float price = bun.getPrice();

        assertEquals(42.5f, price, 0.001f);
    }

    @Test
    public void testWithZeroPrice() {
        Bun bun = new Bun("Бесплатная булочка", 0.0f);

        assertEquals(0.0f, bun.getPrice(), 0.001f);
    }

    @Test
    public void testWithNegativePrice() {
        Bun bun = new Bun("Странная булочка", -10.0f);

        assertEquals(-10.0f, bun.getPrice(), 0.001f);
    }

    @Test
    public void testWithEmptyName() {
        Bun bun = new Bun("", 100.0f);

        assertEquals("", bun.getName());
    }

    @Test
    public void testWithNullName() {
        Bun bun = new Bun(null, 100.0f);

        assertNull(bun.getName());
    }

    @Test
    public void testNameAndPriceIndependence() {
        Bun bun = new Bun("Булочка 1", 10.0f);

        assertEquals("Булочка 1", bun.getName());
        assertEquals(10.0f, bun.getPrice(), 0.001f);

        bun.name = "Булочка 2";
        bun.price = 20.0f;

        assertEquals("Булочка 2", bun.getName());
        assertEquals(20.0f, bun.getPrice(), 0.001f);
    }
}
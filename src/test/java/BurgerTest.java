import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;
import praktikum.Bun;
import praktikum.Burger;
import praktikum.Ingredient;
import praktikum.IngredientType;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

@RunWith(MockitoJUnitRunner.class)
public class BurgerTest {

    @Mock
    private Bun mockBun;

    @Mock
    private Ingredient mockIngredient1;

    @Mock
    private Ingredient mockIngredient2;

    @Mock
    private Ingredient mockIngredient3;

    private Burger burger;

    @Before
    public void setUp() {
        burger = new Burger();

        when(mockBun.getName()).thenReturn("Классическая булочка");
        when(mockBun.getPrice()).thenReturn(50.0f);

        when(mockIngredient1.getType()).thenReturn(IngredientType.SAUCE);
        when(mockIngredient1.getName()).thenReturn("Кетчуп");
        when(mockIngredient1.getPrice()).thenReturn(10.0f);

        when(mockIngredient2.getType()).thenReturn(IngredientType.FILLING);
        when(mockIngredient2.getName()).thenReturn("Сыр");
        when(mockIngredient2.getPrice()).thenReturn(25.0f);

        when(mockIngredient3.getType()).thenReturn(IngredientType.FILLING);
        when(mockIngredient3.getName()).thenReturn("Бекон");
        when(mockIngredient3.getPrice()).thenReturn(35.0f);
    }

    @Test
    public void testSetBuns() {
        burger.setBuns(mockBun);
        assertSame(mockBun, burger.bun);
        verify(mockBun, never()).getName();
    }

    @Test
    public void testAddIngredient() {
        burger.addIngredient(mockIngredient1);
        assertEquals(1, burger.ingredients.size());
        assertSame(mockIngredient1, burger.ingredients.get(0));
    }

    @Test
    public void testAddMultipleIngredients() {
        burger.addIngredient(mockIngredient1);
        burger.addIngredient(mockIngredient2);
        burger.addIngredient(mockIngredient3);
        assertEquals(3, burger.ingredients.size());
        assertSame(mockIngredient1, burger.ingredients.get(0));
        assertSame(mockIngredient2, burger.ingredients.get(1));
        assertSame(mockIngredient3, burger.ingredients.get(2));
    }

    @Test
    public void testRemoveIngredient() {
        burger.addIngredient(mockIngredient1);
        burger.addIngredient(mockIngredient2);
        assertEquals(2, burger.ingredients.size());
        burger.removeIngredient(0);
        assertEquals(1, burger.ingredients.size());
        assertSame(mockIngredient2, burger.ingredients.get(0));
    }

    @Test(expected = IndexOutOfBoundsException.class)
    public void testRemoveIngredientWithInvalidIndex() {
        burger.removeIngredient(0);
    }

    @Test
    public void testMoveIngredientForward() {
        burger.addIngredient(mockIngredient1);
        burger.addIngredient(mockIngredient2);
        burger.addIngredient(mockIngredient3);
        burger.moveIngredient(0, 2);
        assertSame(mockIngredient2, burger.ingredients.get(0));
        assertSame(mockIngredient3, burger.ingredients.get(1));
        assertSame(mockIngredient1, burger.ingredients.get(2));
    }

    @Test
    public void testMoveIngredientBackward() {
        burger.addIngredient(mockIngredient1);
        burger.addIngredient(mockIngredient2);
        burger.addIngredient(mockIngredient3);
        burger.moveIngredient(2, 0);
        assertSame(mockIngredient3, burger.ingredients.get(0));
        assertSame(mockIngredient1, burger.ingredients.get(1));
        assertSame(mockIngredient2, burger.ingredients.get(2));
    }

    @Test
    public void testMoveIngredientToSameIndex() {
        burger.addIngredient(mockIngredient1);
        burger.addIngredient(mockIngredient2);
        burger.moveIngredient(0, 0);
        assertSame(mockIngredient1, burger.ingredients.get(0));
        assertSame(mockIngredient2, burger.ingredients.get(1));
        assertEquals(2, burger.ingredients.size());
    }

    @Test
    public void testGetPriceWithBunOnly() {
        burger.setBuns(mockBun);
        float price = burger.getPrice();
        assertEquals(100.0f, price, 0.001f);
        verify(mockBun, atLeastOnce()).getPrice();
    }

    @Test
    public void testGetPriceWithBunAndIngredients() {
        burger.setBuns(mockBun);
        burger.addIngredient(mockIngredient1);
        burger.addIngredient(mockIngredient2);
        float price = burger.getPrice();
        assertEquals(135.0f, price, 0.001f);
        verify(mockBun, atLeastOnce()).getPrice();
        verify(mockIngredient1, atLeastOnce()).getPrice();
        verify(mockIngredient2, atLeastOnce()).getPrice();
    }

    @Test
    public void testGetPriceWithEmptyIngredients() {
        burger.setBuns(mockBun);
        float price = burger.getPrice();
        assertEquals(100.0f, price, 0.001f);
    }

    @Test
    public void testGetPriceWithZeroPriceIngredients() {
        burger.setBuns(mockBun);
        when(mockIngredient1.getPrice()).thenReturn(0.0f);
        burger.addIngredient(mockIngredient1);
        float price = burger.getPrice();
        assertEquals(100.0f, price, 0.001f);
    }

    @Test
    public void testGetReceiptWithBunOnly() {
        burger.setBuns(mockBun);
        when(mockBun.getName()).thenReturn("Булочка");
        String receipt = burger.getReceipt();

        assertNotNull(receipt);
        assertTrue("Receipt should contain bun name", receipt.contains("Булочка"));
        assertTrue("Receipt should contain Price", receipt.contains("Price:"));
    }

    @Test
    public void testGetReceiptWithIngredients() {
        burger.setBuns(mockBun);
        burger.addIngredient(mockIngredient1);
        burger.addIngredient(mockIngredient2);
        when(mockBun.getName()).thenReturn("Булочка");

        String receipt = burger.getReceipt();

        assertNotNull(receipt);
        assertTrue("Receipt should contain sauce", receipt.contains("sauce"));
        assertTrue("Receipt should contain filling", receipt.contains("filling"));
        assertTrue("Receipt should contain кетчуп", receipt.contains("Кетчуп"));
        assertTrue("Receipt should contain сыр", receipt.contains("Сыр"));
    }

    @Test
    public void testGetReceiptFormatting() {
        burger.setBuns(mockBun);
        when(mockBun.getName()).thenReturn("Бриошь");

        String receipt = burger.getReceipt();

        assertNotNull(receipt);
        assertTrue("Receipt should contain bun name", receipt.contains("Бриошь"));
        assertTrue("Receipt should contain Price", receipt.contains("Price:"));
        assertTrue("Receipt should contain bun wrapper", receipt.contains("===="));
    }

    @Test
    public void testIntegrationWithRealBunAndIngredients() {
        Bun realBun = new Bun("Интеграционная булочка", 60.0f);
        Ingredient realIngredient = new Ingredient(IngredientType.FILLING, "Котлета", 45.0f);

        burger.setBuns(realBun);
        burger.addIngredient(realIngredient);

        assertEquals(165.0f, burger.getPrice(), 0.001f);
        assertTrue(burger.getReceipt().contains("Котлета"));
        assertTrue(burger.getReceipt().contains("Интеграционная булочка"));
    }

    @Test
    public void testIngredientOrderAfterMultipleOperations() {
        burger.setBuns(mockBun);
        burger.addIngredient(mockIngredient1); // индекс 0: Кетчуп
        burger.addIngredient(mockIngredient2); // индекс 1: Сыр
        burger.addIngredient(mockIngredient3); // индекс 2: Бекон

        // Начальный порядок: [Кетчуп, Сыр, Бекон]

        // Перемещаем элемент с индексом 2 (Бекон) на позицию 0
        burger.moveIngredient(2, 0);
        // Теперь порядок: [Бекон, Кетчуп, Сыр]

        // Удаляем элемент с индексом 1 (Кетчуп)
        burger.removeIngredient(1);
        // Теперь порядок: [Бекон, Сыр]

        assertEquals(2, burger.ingredients.size());
        assertSame("First ingredient should be Бекон", mockIngredient3, burger.ingredients.get(0));
        assertSame("Second ingredient should be Сыр", mockIngredient2, burger.ingredients.get(1));
    }

    @Test
    public void testRemoveIngredientFromEnd() {
        burger.addIngredient(mockIngredient1);
        burger.addIngredient(mockIngredient2);
        burger.addIngredient(mockIngredient3);

        burger.removeIngredient(2);

        assertEquals(2, burger.ingredients.size());
        assertSame(mockIngredient1, burger.ingredients.get(0));
        assertSame(mockIngredient2, burger.ingredients.get(1));
    }

    @Test
    public void testMoveIngredientWithInvalidIndex() {
        burger.addIngredient(mockIngredient1);
        burger.addIngredient(mockIngredient2);

        try {
            burger.moveIngredient(5, 0);
            fail("Expected IndexOutOfBoundsException");
        } catch (IndexOutOfBoundsException e) {
            // Expected
        }
    }

    @Test
    public void testGetPriceWithMultipleIngredients() {
        burger.setBuns(mockBun);
        burger.addIngredient(mockIngredient1); // 10
        burger.addIngredient(mockIngredient2); // 25
        burger.addIngredient(mockIngredient3); // 35

        float price = burger.getPrice();
        // 100 + 10 + 25 + 35 = 170
        assertEquals(170.0f, price, 0.001f);
    }

    @Test
    public void testGetReceiptWithAllIngredients() {
        burger.setBuns(mockBun);
        burger.addIngredient(mockIngredient1);
        burger.addIngredient(mockIngredient2);
        burger.addIngredient(mockIngredient3);
        when(mockBun.getName()).thenReturn("Булочка");

        String receipt = burger.getReceipt();

        assertTrue(receipt.contains("sauce"));
        assertTrue(receipt.contains("filling"));
        assertTrue(receipt.contains("Кетчуп"));
        assertTrue(receipt.contains("Сыр"));
        assertTrue(receipt.contains("Бекон"));
    }
}
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import praktikum.Bun;
import praktikum.Burger;
import praktikum.Ingredient;
import praktikum.IngredientType;

import java.util.Arrays;
import java.util.Collection;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

@RunWith(Parameterized.class)
public class BurgerPriceParameterizedTest {

    private Burger burger;
    private Bun mockBun;
    private Ingredient mockIngredient1;
    private Ingredient mockIngredient2;
    private float bunPrice;
    private float ingredient1Price;
    private float ingredient2Price;
    private float expectedPrice;

    public BurgerPriceParameterizedTest(float bunPrice, float ingredient1Price,
                                        float ingredient2Price, float expectedPrice) {
        this.bunPrice = bunPrice;
        this.ingredient1Price = ingredient1Price;
        this.ingredient2Price = ingredient2Price;
        this.expectedPrice = expectedPrice;
    }

    @Parameterized.Parameters
    public static Collection<Object[]> data() {
        return Arrays.asList(new Object[][]{
                {50.0f, 10.0f, 20.0f, 130.0f},   // 50*2 + 10 + 20 = 130
                {0.0f, 10.0f, 20.0f, 30.0f},      // 0*2 + 10 + 20 = 30
                {100.0f, 0.0f, 0.0f, 200.0f},     // 100*2 + 0 + 0 = 200
                {75.5f, 25.5f, 15.0f, 191.5f},    // 75.5*2 + 25.5 + 15 = 191.5
                {-10.0f, 5.0f, 5.0f, -10.0f}      // -10*2 + 5 + 5 = -10
        });
    }

    @Before
    public void setUp() {
        // Создаем моки вручную, так как @Mock не работает с Parameterized
        mockBun = mock(Bun.class);
        mockIngredient1 = mock(Ingredient.class);
        mockIngredient2 = mock(Ingredient.class);

        burger = new Burger();

        when(mockBun.getPrice()).thenReturn(bunPrice);
        when(mockIngredient1.getPrice()).thenReturn(ingredient1Price);
        when(mockIngredient2.getPrice()).thenReturn(ingredient2Price);

        // Настраиваем другие необходимые методы
        when(mockBun.getName()).thenReturn("Тестовая булочка");
        when(mockIngredient1.getName()).thenReturn("Ингредиент 1");
        when(mockIngredient1.getType()).thenReturn(IngredientType.SAUCE);
        when(mockIngredient2.getName()).thenReturn("Ингредиент 2");
        when(mockIngredient2.getType()).thenReturn(IngredientType.FILLING);

        burger.setBuns(mockBun);
        burger.addIngredient(mockIngredient1);
        burger.addIngredient(mockIngredient2);
    }

    @Test
    public void testParameterizedPrice() {
        assertEquals(expectedPrice, burger.getPrice(), 0.001f);
    }

    @Test
    public void testParameterizedPriceWithVerification() {
        float actualPrice = burger.getPrice();
        assertEquals(expectedPrice, actualPrice, 0.001f);

        // Проверяем, что методы цены были вызваны
        verify(mockBun, atLeastOnce()).getPrice();
        verify(mockIngredient1, atLeastOnce()).getPrice();
        verify(mockIngredient2, atLeastOnce()).getPrice();
    }
}
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.junit.MockitoJUnitRunner;
import praktikum.Ingredient;
import praktikum.IngredientType;

import static org.junit.Assert.*;

@RunWith(MockitoJUnitRunner.class)
public class IngredientTest {

    @Test
    public void testConstructorWithSauce() {
        // Arrange
        IngredientType expectedType = IngredientType.SAUCE;
        String expectedName = "Кетчуп";
        float expectedPrice = 10.0f;

        // Act
        Ingredient ingredient = new Ingredient(expectedType, expectedName, expectedPrice);

        // Assert
        assertEquals(expectedType, ingredient.getType());
        assertEquals(expectedName, ingredient.getName());
        assertEquals(expectedPrice, ingredient.getPrice(), 0.001f);
    }

    @Test
    public void testConstructorWithFilling() {
        // Arrange
        IngredientType expectedType = IngredientType.FILLING;
        String expectedName = "Сыр";
        float expectedPrice = 25.0f;

        // Act
        Ingredient ingredient = new Ingredient(expectedType, expectedName, expectedPrice);

        // Assert
        assertEquals(expectedType, ingredient.getType());
        assertEquals(expectedName, ingredient.getName());
        assertEquals(expectedPrice, ingredient.getPrice(), 0.001f);
    }

    @Test
    public void testGetPrice() {
        // Arrange
        Ingredient ingredient = new Ingredient(IngredientType.SAUCE, "Майонез", 15.5f);

        // Act
        float price = ingredient.getPrice();

        // Assert
        assertEquals(15.5f, price, 0.001f);
    }

    @Test
    public void testGetName() {
        // Arrange
        Ingredient ingredient = new Ingredient(IngredientType.FILLING, "Бекон", 35.0f);

        // Act
        String name = ingredient.getName();

        // Assert
        assertEquals("Бекон", name);
    }

    @Test
    public void testGetType() {
        // Arrange
        Ingredient ingredient = new Ingredient(IngredientType.SAUCE, "Горчица", 8.0f);

        // Act
        IngredientType type = ingredient.getType();

        // Assert
        assertEquals(IngredientType.SAUCE, type);
    }

    @Test
    public void testWithZeroPrice() {
        // Arrange & Act
        Ingredient ingredient = new Ingredient(IngredientType.SAUCE, "Бесплатный соус", 0.0f);

        // Assert
        assertEquals(0.0f, ingredient.getPrice(), 0.001f);
    }

    @Test
    public void testWithNegativePrice() {
        // Arrange & Act
        Ingredient ingredient = new Ingredient(IngredientType.FILLING, "Странная начинка", -15.0f);

        // Assert
        assertEquals(-15.0f, ingredient.getPrice(), 0.001f);
    }

    @Test
    public void testWithEmptyName() {
        // Arrange & Act
        Ingredient ingredient = new Ingredient(IngredientType.SAUCE, "", 10.0f);

        // Assert
        assertEquals("", ingredient.getName());
    }

    @Test
    public void testWithNullName() {
        // Arrange & Act
        Ingredient ingredient = new Ingredient(IngredientType.FILLING, null, 20.0f);

        // Assert
        assertNull(ingredient.getName());
    }

    @Test
    public void testDirectFieldAccess() {
        // Arrange
        Ingredient ingredient = new Ingredient(IngredientType.SAUCE, "Оригинал", 10.0f);

        // Act - меняем поля напрямую (так как они public)
        ingredient.type = IngredientType.FILLING;
        ingredient.name = "Измененный";
        ingredient.price = 20.0f;

        // Assert
        assertEquals(IngredientType.FILLING, ingredient.getType());
        assertEquals("Измененный", ingredient.getName());
        assertEquals(20.0f, ingredient.getPrice(), 0.001f);
    }

    @Test
    public void testDifferentIngredientTypes() {
        // Act
        Ingredient sauce = new Ingredient(IngredientType.SAUCE, "Соус", 5.0f);
        Ingredient filling = new Ingredient(IngredientType.FILLING, "Начинка", 30.0f);

        // Assert
        assertEquals(IngredientType.SAUCE, sauce.getType());
        assertEquals(IngredientType.FILLING, filling.getType());
        assertNotEquals(sauce.getType(), filling.getType());
    }
}
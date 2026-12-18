import com.example.Feline;
import com.example.Lion;
import org.junit.jupiter.api.Test;
import org.mockito.Spy;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import java.util.List;

public class LionTest {

    @Spy
    private Lion lion;

    //Подсказала правильный вид теста с Exeption - ИИ Яндекс-практикума
    @Test
    void constructorNoSexThrowExeption() throws Exception {
        Feline mockFeline = mock(Feline.class);

        Exception thrown = assertThrows(Exception.class, () -> {
            new Lion("Гермафродит", mockFeline);
        });

        assertEquals("Используйте допустимые значения пола животного - самей или самка", thrown.getMessage());
    }

    @Test
    void constructorShouldCreateMaleLionWithMane() throws Exception {
        Feline feline = mock(Feline.class);
        lion = new Lion("Самец", feline);
        assertAll(
                "Проверка создания самца льва",
                () -> assertTrue(lion.doesHaveMane(), "У самца должна быть грива"),
                () -> assertNotNull(lion, "Объект Lion не должен быть null")
        );
    }

    @Test
    void constructorShouldCreateFemaleLionWithoutMane() throws Exception {
        Feline feline = mock(Feline.class);
        lion = new Lion("Самка", feline);
        assertAll(
                "Проверка создания самки льва",
                () -> assertFalse(lion.doesHaveMane(), "У самки не должна быть грива"),
                () -> assertNotNull(lion, "Объект Lion не должен быть null")
        );
    }

    @Test
    void getKittensNoParamInvokeReturnFelineGetKittens() throws Exception {
        Feline mockFeline = mock(Feline.class);
        when(mockFeline.getKittens()).thenReturn(5);

        Lion lion = new Lion("Самец", mockFeline);
        int result = lion.getKittens();

        assertEquals(5, result);
        verify(mockFeline).getKittens();
    }

    //Подсказала ИИ
    @Test
    void getFoodNoParamInvokeReturnFoodForPredator() throws Exception {
        Feline mockFeline = mock(Feline.class);
        when(mockFeline.getFood("Хищник")).thenReturn(List.of("Животные", "Птицы", "Рыба"));

        lion = new Lion("Самец", mockFeline);
        List<String> result = lion.getFood();

        assertEquals(List.of("Животные", "Птицы", "Рыба"), result);
        verify(mockFeline).getFood("Хищник");
    }
}

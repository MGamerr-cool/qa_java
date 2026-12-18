import com.example.Feline;
import com.example.LionAlex;
import org.junit.jupiter.api.Test;
import org.mockito.Spy;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class LionAlexTest {
    @Spy
    private LionAlex Alex;

    @Test
    void constructorNoParamInvokeShouldCreateCorrectLion() throws Exception {
        Feline mockFeline = mock(Feline.class);
        Alex = new LionAlex(mockFeline);
        assertAll(
                "Проверка создания льва Алекса",
                () -> assertTrue(Alex.doesHaveMane(), "У Алекса должна быть грива"),
                () -> assertNotNull(Alex, "Объект Lion не должен быть null")
        );
    }

    @Test
    void getFriendsNoParamsInvokeReturnListOfFriends() throws Exception {
        Feline mockFeline = mock(Feline.class);
        Alex = new LionAlex(mockFeline);
        List<String> friends = Alex.getFriends();
        assertEquals(List.of("Марти", "Глория", "Мелмен"), friends);
    }

    @Test
    void getPlaceOfLivingNoParamsInvokeReturnNewYork() throws Exception {
        Feline mockFeline = mock(Feline.class);
        Alex = new LionAlex(mockFeline);
        assertEquals("Нью-Йоркский зоопарк", Alex.getPlaceOfLiving());
    }

    @Test
    void getKittensNoParamInvokeReturnZero() throws Exception {
        Feline mockFeline = mock(Feline.class);
        Alex = new LionAlex(mockFeline);
        assertEquals(0, Alex.getKittens());
    }
}

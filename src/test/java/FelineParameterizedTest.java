import com.example.Feline;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.Spy;

public class FelineParameterizedTest {

    @Spy
    private Feline feline = new Feline();

    @ParameterizedTest
    @ValueSource(ints = {-1, 0, 1, 2, 5})
    void getKittensShouldReturnPassedCount(int count) {

        int result = feline.getKittens(count);
        Assertions.assertEquals(count, result, "Для count = " + count + " должно возвращаться то же число");
    }

}

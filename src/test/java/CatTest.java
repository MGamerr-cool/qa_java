import com.example.Cat;
import com.example.Feline;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mockito;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class CatTest {

    @Spy
    private Cat cat = new Cat(new Feline());

    @Test
    void getSoundNoParamInvokeReturnMeow() {
        cat.getSound();
        Assertions.assertEquals("Мяу", cat.getSound());
    }

    @Test
    void getFoodNoParamInvokeReturnEatMeat() throws Exception {
        cat.getFood();
        Mockito.verify(cat, Mockito.times(1)).getFood();
    }

}

import com.example.Feline;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mockito;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

@ExtendWith(MockitoExtension.class)
public class FelineTest {

    @Spy
    private Feline feline;

    @Test
    void getKittensNoParamInvokeGetKittensWith1() {
        feline.getKittens();
        Mockito.verify(feline, Mockito.times(1)).getKittens(1);
    }

    @Test
    void getFamilyNoParamInvokeReturnFeline() {
        feline.getFamily();
        Assertions.assertEquals("Кошачьи", feline.getFamily(), "Семейство не кошачьи");
    }

    @Test
    void eatMeatNoParamInvokeReturnGetFoodFeline() throws Exception {
        feline.eatMeat();
        Assertions.assertEquals(List.of("Животные", "Птицы", "Рыба"), feline.eatMeat());
    }
}

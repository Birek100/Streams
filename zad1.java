import java.util.Arrays;
import java.util.List;

public class zad1 {
    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(15, 8, 23, 4, 42, 16, 11, 30, 7, 19, 2, 35, 28, 13, 6);

      
        
        List<Integer> result = numbers.stream()
            .filter(x -> x % 2 == 0)
            .sorted()
            .toList();
            
        System.out.println(result);

          /*[2, 4, 6, 8, 16, 28, 30, 42]
        **Wymagania:**
        - Użyj Stream API
        - Zastosuj operację `filter()`
        - Użyj `sorted()`
        - Zwróć wynik jako `List<Integer>`
        */

    }
}


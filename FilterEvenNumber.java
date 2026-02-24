
import java.util.Arrays;
import java.util.List;

public class FilterEvenNumber {
    public static void main(String[] args) {

    List<Integer> numbers = Arrays.asList(1, 20, 3, 43, 56, 35, 76, 98);

    List<Integer> EvenNumbers = numbers.stream().filter(n -> n  %2 == 0).toList();

    System.out.println("Even Numbers : " + EvenNumbers);
    }
}

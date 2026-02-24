
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class MaximumNumber {
    public static void main(String[] args){
        List<Integer> numbers = Arrays.asList(10, 100, 75, 50, 25, 200);
        Optional<Integer> max = numbers.stream().max(Integer::compareTo);
        System.out.println("Maximum Number : " + max.get());
    }
}

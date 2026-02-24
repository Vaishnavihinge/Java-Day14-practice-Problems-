
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class ConvertToUppercase {
    public static void main(String[] args){
        List<String> names = Arrays.asList("abc", "dEf" ,"ghi", "jkl", "Mno");

        List<String> UpperNames = names.stream().map(name -> name.toUpperCase()).collect(Collectors.toList());
        System.out.println("Upper case names : " + UpperNames);
    }
}

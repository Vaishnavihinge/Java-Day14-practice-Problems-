import java.util.function.Function;

public class InstanceMethodRef {
    public String toUpper(String str){
        return str.toUpperCase();
    }
    public static void main(String[] args){
        InstanceMethodRef obj = new InstanceMethodRef();
        Function<String, String> upperCase = obj::toUpper;

        System.out.println(upperCase.apply("Vaishnavi"));
    }
}

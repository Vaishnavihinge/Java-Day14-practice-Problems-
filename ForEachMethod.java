import java.util.Arrays;
import java.util.List;

public class ForEachMethod {
    public static void main(String[] args){
        List<String> order = Arrays.asList("Mobile", "Laptop,", "Bluetooth");
        System.out.println("Order Processing: ");
        order.forEach(orders -> System.out.println(orders + "Order process succefully"));
    }
}

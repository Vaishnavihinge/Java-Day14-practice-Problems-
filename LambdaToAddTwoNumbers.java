interface Add{
    int sum(int a, int b);
}
public class LambdaToAddTwoNumbers {
    public static void main(String[] args){
        Add add = ((a, b) -> a+b);
        int result = add.sum(30, 70);
        System.out.println("Sum : " + result);
    }
}

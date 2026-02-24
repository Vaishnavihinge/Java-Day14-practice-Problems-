public class FunctionalInterfaceSystem {
    @FunctionalInterface
    interface LoanApproval{
        boolean EligibilityCheck(Customer customer);
    }
    static class Customer{
        String name;
        int age;
        double salary;
        Customer(String name, int age, double salary){
            this.name = name;
            this.age = age;
            this.salary = salary;
        }
    }
    public static void processLoan(Customer customer, LoanApproval approval){
        if(approval.EligibilityCheck(customer))
        {
            System.out.println(customer.name + " is eligible for loan");
        }else{
            System.out.println(customer.name + " Not eligible for loan ");
        }
    }
    public static void main(String[] args){
        Customer c1 = new Customer("ABC", 22, 400000);
        LoanApproval approvalLambda = (customer)->customer.age>=21 && customer.salary>=30000;
        processLoan(c1, approvalLambda);
    }
}

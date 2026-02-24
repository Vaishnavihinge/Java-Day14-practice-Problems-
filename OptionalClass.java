import java.util.Optional;

//User login system : check the user email exist in the database

public class OptionalClass {
    public static Optional<String>findUserEmail(String username) {
        if(username.equals("Vaishnavi")){
            return Optional.of("Vaishnavi@gmail.com");
        }else {
            return Optional.empty();
        }
    }
    public static void main(String[] args){
        Optional<String> user1 = findUserEmail("Vaishnavi");
        Optional<String> user2 = findUserEmail("Amit");

        user1.ifPresent(email -> System.out.println("User1 Email : " + email));

        String email2 = user2.orElse("Default Email : notfount@gmail.com");
        System.out.println("Default Email : " + email2);
    }
}

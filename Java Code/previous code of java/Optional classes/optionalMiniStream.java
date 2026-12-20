import java.util.Optional;

public class optionalMiniStream {
    public static void main(String[] args) {
        // User user = getUser();
        //     if(user != null){
        //         Address add = user.address;
        //         if(add != null){
        //             String city = add.city;
        //             if(city != null){
        //                 System.out.println(city);
        //             }
        //         }
        //     }
            // this upper code is too-lengthy.
        Optional <User> user = getUser();
            // user.map(x -> x.address)
            //     .map(y -> y.city)
            //     .ifPresent(System.out::println);


                user.flatMap(x -> x.address)
                    .map(y -> y.city)
                    .filter(z -> z.length() > 2)
                    .ifPresentOrElse(System.out::println, () -> System.out.println("Empty"));


    }
    private static Optional<User> getUser(){
        Address a = new Address();
        a.city = "Delhi";

        User u = new User();
        u.address = Optional.of(a);
        //return u;
        return Optional.of(u);
    }
}
class User{
    //public Address address;
    public Optional <Address> address;
}
class Address {
    public String city;
}
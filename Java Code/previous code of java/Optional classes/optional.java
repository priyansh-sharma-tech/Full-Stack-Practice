import java.util.Optional;

public class optional {
    public static void main(String[] args) {
        Optional<String> name = getName();
            System.out.println(name.get());
            //orr------>
            if(name.isPresent()){
                System.out.println(name.get());
            }
            //orr----->
            name.ifPresent(System.out::println);
            //orr--->
            System.out.println(name.orElse("unknown"));
            //or ---->
           System.out.println( name.orElseGet(() -> "no value"));
           // orrr---->
           System.out.println(name.orElseThrow());
           //orrr---->
           name.ifPresentOrElse(System.out::println,() -> System.out.println("Unknown value"));

    }
    public static Optional<String> getName(){
        //return Optional.of("Aditya");
        return Optional.ofNullable(null);
        //return Optional.empty();
    }
}

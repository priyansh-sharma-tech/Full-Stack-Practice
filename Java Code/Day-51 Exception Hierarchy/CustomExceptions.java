public class CustomExceptions {
    public static void main(String[] args) {
         System.out.println("Printing first step");
       try{
         checkEligibility(-19);
       }
       catch(InvalidAgeException e ){
        System.out.println(e.getMessage());
       }
       System.out.println("Printin second step");
    }
     private static void checkEligibility (int age) throws InvalidAgeException{
        if(age<=0){// yaha pr me khud illegalArgumentException throw kr ra hu na ki JVM.
            throw new InvalidAgeException ("Age can't be negative");
        }
        if(age > 18){
            System.out.println("You are eligible to vote");
        }
    }
}
class InvalidAgeException extends Exception{
    public InvalidAgeException(String message){
        super(message);
    }
}

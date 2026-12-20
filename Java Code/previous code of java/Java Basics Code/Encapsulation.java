public class Encapsulation {
    public static void main(String[] args) {
      BankAccount ba = new BankAccount ();
        ba.deposit(500);
        ba.withdraw(200);
        System.out.println(ba.getBalance());

    }
}
class BankAccount{
    private double balance;// "private" only can be accessed inside the class(BankAccount);


    public void deposit (int amount){// 'public' anyone can access.
        balance += amount;
    }
    public void withdraw (int amount){
        balance -= amount;
    }
    // geters / setters
    public double getBalance (){
        return balance;
    }
}
class Student{
    private String name;
    private int age;
    private int rollNumber;
    private String college;

    Student(String name, int age, int rollNumber, String college){
        this.name = name;
        this.age = age;
        this.rollNumber = rollNumber;
        this.college = college;
    }
    // getters / setters---> inka kaam proper validations lagana ha taki koi bhi unnecessary values na daale.
    public String getCollege(){
        return name;
    }
    public void setCollege(String college){
        // validations ---> college should be real.
        this.college = college;
    }
}
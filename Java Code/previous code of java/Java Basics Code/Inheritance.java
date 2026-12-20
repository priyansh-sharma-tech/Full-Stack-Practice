public class Inheritance {
    public static void main(String[] args) {
        EngineeringStudent es = new EngineeringStudent();
    }
}
class Student { // parent class.
    String name;
    int age;
    int rollNumber;
    

    void Print() {
    System.out.println(name + ", " + age + ", " + rollNumber );}
}
class EngineeringStudent extends Student{ // child class.
   String college;
    
   void Print() {
    super.Print();
    System.out.println(college);
   }
}
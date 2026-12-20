public class CallByValue2 {
    public static void main(String[] args) {
        // Call by Value----> 02 Case


        Random r1 = new Random(4, 5);
        Random r2 = new Random(r1);  // Deep Copy
        Random r3 = r1; //Shallow copy
            System.out.println(r1.x + ", " + r1.y); // Result---> 4, 5
            addTen(r1);
            System.out.println(r1.x + ", " + r1.y); // Result ---> 14, 15
        
    }
    static void addTen(Random r){
        r.x = r.x + 10;
        r.y = r.y + 10;
    }
}
class Random{
    int x;
    int y;

        Random(int x, int y){
            this.x = x;
            this.y = y;
        }
        Random(Random r){ // Deep copy cunstroctor
            this.x = r.x;
            this.y = r.y;

        }

}
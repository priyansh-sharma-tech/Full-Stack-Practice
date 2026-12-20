public class CallByValue {
    public static void main(String[] args) {
        // call by value: case 01
        int x = 4;
        int y = 5;
            System.out.println(x + ", " + y); //Result ---> 4, 5
        addTen(x, y);
            System.out.println(x + ", " + y);//Result ---> 4, 5 (kuki addTen  ki call values Dynamic hoti ha.)
    }   
    static void addTen(int x, int y){
        x = x + 10;
        y = y + 10;

    } 
}

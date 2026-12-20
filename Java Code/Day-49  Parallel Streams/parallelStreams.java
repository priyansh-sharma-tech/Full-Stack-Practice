import java.util.*;
public class parallelStreams {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>(List.of(1,2,3,4,5,6,7,8,9,10,11));
            // Sequential Stream--->
                list.stream()
                    .map(x -> x*2)//stateless operation--> it does'nt wait for other values.
                    .sorted()// statefull --> it waits for all values to come.
                    .forEach(System.out::println);
            // Parallel Stream--->
                list.parallelStream()
                    .map(x -> x*2)
                    //.forEach(System.out::println); // bcs, ||stream use threading so order is not maintained.
                    .forEachOrdered(System.out::println);// this is just to maintain the order of the ||stream.
        // but forEach() is slower and also distroys ||ism.
    }

}

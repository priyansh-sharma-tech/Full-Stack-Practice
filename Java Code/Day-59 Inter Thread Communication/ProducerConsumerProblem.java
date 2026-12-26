public class ProducerConsumerProblem {
    public static void main(String[] args) {
        dBox box = new dBox();
        Thread t1 = new Thread(()->{
            for (int i =1; i<=20; i++){
                try{
                    Thread.sleep(100);
                }
                catch(Exception e ){}
                box.producer(i);
            }
        });
        Thread t2 = new Thread(()->{
            for(int i = 1; i<=20; i++){
                try{
                    Thread.sleep(70 );
                }
                catch(Exception e){}
                box.consumer();
            }
        });
            t1.start();
            t2.start();
    }
}
class dBox {
    Integer item;
    Boolean flag = false;
        void producer(int value){
            item = value;
            flag = true;
            System.out.println("Producer Produces " + item);
        }
        void consumer(){
            System.out.println("Consumer Consumes " + item);
            item = null;
            flag = false;
        }
}
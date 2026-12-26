public class ProducerConsumerProblem2 {
    public static void main(String[] args) {
         cBox box = new cBox();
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
class cBox {
    volatile Integer item;
    volatile Boolean flag = false;
         void producer(int value){
            while(flag == true){  // infinite loop and this way is totaly wrong..
                // do nothing........
            }
            item = value;
            flag = true;
            System.out.println("Producer Produces " + item);
        }
        void consumer(){
            while(flag == false){// infinitee loop and this way is totaaly wrong..
                // do nothing.........
            }
            System.out.println("Consumer Consumes " + item);
            item = null;
            flag = false;
        }
}
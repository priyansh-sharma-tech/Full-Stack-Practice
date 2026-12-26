public class ProducerConsumerSolution {
    public static void main(String[] args) {
        Box box = new Box();
        Thread t1 = new Thread(()-> {
            for (int i = 1; i<=20; i++){
                try{
                    Thread.sleep(100);
                    box.producer(i);
                }
                catch(Exception e ){}
            }
        });
        Thread t2 = new Thread(()-> {
            for(int i = 1; i<=20; i++){
                try{
                    Thread.sleep(70);
                    box.consumer();
                }
                catch(Exception e){}
            }
        });
            t1.start();
            t2.start();
    }
}
class Box {
    volatile Integer item;
    volatile Boolean flag = false;
        synchronized void producer(int value) throws InterruptedException{
            while(flag == true){  
               wait();
            }
            item = value;
            flag = true;
            System.out.println("Producer Produces " + item);
            notify();
        }
        synchronized void consumer() throws InterruptedException{
            //System.out.println("consumer check flag " + flag);
            while(flag == false){
                wait();
            }
            System.out.println("Consumer Consumes " + item);
            item = null;
            flag = false;
            notify();
        }
}
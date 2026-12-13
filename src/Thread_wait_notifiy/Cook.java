package Thread_wait_notifiy;
import java.util.concurrent.ArrayBlockingQueue;


public class Cook extends Thread{
    ArrayBlockingQueue<String> queue;


    public Cook(ArrayBlockingQueue<String> queue) {
        this.queue = queue;
    }
    @Override
    public void run() {
        while(true){
            //不断地把面条放到阻塞队列当中
            try {
                queue.put("面条");
                System.out.println("厨师做了:面条");
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }//底层有锁不需要单独加锁
    }
}

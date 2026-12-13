package Thread_wait_notifiy;

import java.util.concurrent.ArrayBlockingQueue;

public class Foodie extends Thread{

    ArrayBlockingQueue<String> queue;


    public Foodie(ArrayBlockingQueue<String> queue) {
        this.queue = queue;
    }
    @Override
    public void run() {
        //不断地从阻塞队列中获取面条
        while(true){
            try {
                String take = queue.take();
                System.out.println("吃货吃了:"+take);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }//底层带锁不需要单独加锁
            

        }
    }
}

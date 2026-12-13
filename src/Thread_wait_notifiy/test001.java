package Thread_wait_notifiy;

import java.util.concurrent.ArrayBlockingQueue;

/*阻塞队列实现等待唤醒机制*/
public class test001 {
    static void main(String[] args) {
        /*需求：利用阻塞队列完成生产者消费者（等待唤醒机制）代码
        * 生产者消费者必须使用同一个队列*/

        //1,创建阻塞队列
        ArrayBlockingQueue<String> queue = new ArrayBlockingQueue<>(1);

        //2，创建线程对象并把阻塞队列传递过去
        Cook cook = new Cook(queue);
        Foodie foodie = new Foodie(queue);


        //开启线程
        cook.start();
        foodie.start();


    }


}

package thread03_producer_consumer;
/*生产者消费者代码实现*/
public class test001 {
    static void main(String[] args) {
        /*完成生产者消费者（等待唤醒机制）的代码
        *    实现线程的轮换执行效果
        * */

        //创建线程对象
        cook c = new cook();
        foodie f = new foodie();

        c.setName("厨师线程");
        f.setName("食客线程");
        c.start();
        f.start();

    }
}

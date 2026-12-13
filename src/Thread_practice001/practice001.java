package Thread_practice001;
/*多线程的综合练习--对应MyThread类*/
public class practice001 {
    /*需求分析：
    * 一共1000张电影票，可以在两个窗口上领取，假设每次领取的时间为3000毫秒，
    * 要求：请用多线程模拟卖票过程并打印剩余电影票的数量*/
    static void main(String[] args) {
        //创建两个窗口,两个窗口共享同一批1000张票
        MyThread_001 t1 = new MyThread_001();
        MyThread_001 t2 = new MyThread_001();
        t1.setName("窗口1");
        t2.setName("窗口2");

        //启动窗口开始领票
        t1.start();
        t2.start();
    }
}

package Thread_practice001;
/* 线程综合练习：抢红包*/
/*假设：100块，分成3个红包，现在有五个人去抢。
* 其中，红包是共享数据。
* 五个人是五条线程。
* 打印结果如下：
* xxx抢到了xxx元
* xxx抢到了xxx元
* xxx抢到了xxx元
* xxx没抢到
* xxx没抢到*/
public class practice002 {
    public static void main(String[] args) {
        MyThread_002 t1 = new MyThread_002();
        MyThread_002 t2 = new MyThread_002();
        MyThread_002 t3= new MyThread_002();
        MyThread_002 t4 = new MyThread_002();
        MyThread_002 t5 = new MyThread_002();

        t1.setName("一号");
        t2.setName("二号");
        t3.setName("三号");
        t4.setName("四号");
        t5.setName("五号");

        t1.start();
        t2.start();
        t3.start();
        t4.start();
        t5.start();

    }
}

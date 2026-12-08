package 多线程03_生产者消费者;

public class Desk {
/*作用：
* 控制生产者消费者的执行*/

    public static int foodFlog = 0;//0表示没有食物 1表示有食物
    public static int count = 10;//总个数

    //锁对象
    public static Object lock = new Object();
}

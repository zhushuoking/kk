package Thread_practice001;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class MyThread_001 extends Thread {

    /*一共1000张票,两个窗口共享,所以用static修饰保证票数只有一份
    如果不加锁会出现线程安全问题:两个窗口同时领取同一张票,导致剩余数量出错*/
    static int ticket = 1000;

    //锁对象一定要是唯一的,用static保证两个窗口用的是同一把锁
    static Lock lock = new ReentrantLock();

    @Override
    public void run() {
        while (true) {
            lock.lock();//加锁
            try {
                if (ticket > 0) {
                    //模拟每次领取耗时3000毫秒
                    Thread.sleep(3000);
                    ticket--;
                    System.out.println(getName() + "领取了一张电影票,剩余" + ticket + "张");
                } else {
                    System.out.println(getName() + ":电影票已领完");
                    break;
                }
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            } finally {
                lock.unlock();//解锁
            }
        }
    }
}

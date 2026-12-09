package thread02;


import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class MyThread extends Thread{

    /*如果不给ticket加锁则会出现线程安全问题比如说多个线程同时读取ticket和同时修改ticket，就会导致票数错误
    锁的格式：
    synchronized (锁对象){
        操作共享数据的代码
    }
    特点1：锁默认打开，一个进程进去后自动上锁
    特点2：里面的代码全部执行完毕，线程出来，锁自动打开
    * */
    static int ticket = 0;//有100张票所以ticket为0-99

    //这里的锁对象一定要是唯一的
    static Object obj = new Object();//锁对象可以是任意对象
    static Lock lock = new ReentrantLock();

    @Override
    public void run() {
       while(true){
           //使用lock锁进行加锁和解锁
           lock.lock();//加锁
           //synchronized (obj){

           try {
               if(ticket < 100){

                       Thread.sleep(100);

                   ticket = ticket + 1;
                   System.out.println(getName()+"票号为"+ticket);
               }else{
                   break;
               }
           } catch (InterruptedException e) {
               throw new RuntimeException(e);
           } finally {
               lock.unlock();//解锁
           }

           // }//代码加锁
       }

    }
}

package thread;

public class MyRun implements Runnable{
    @Override
    public void run() {
        //书写线程要实现的方法
        for (int i = 0; i < 50; i++) {
            Thread t = Thread.currentThread();//获取当前线程对象
            System.out.println(t.getName() + "hello world");
        }
    }
}

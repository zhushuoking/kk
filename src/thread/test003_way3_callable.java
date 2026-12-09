package thread;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.Future;

/*多线程的第三种实现方式--Mycallable类*/
public class test003_way3_callable {
    static void main(String[] args) throws ExecutionException, InterruptedException {
        /*多线程的第三种实现方法：
        * 特点：可以获取到线程的运行结果
        * 1，创建一个MyCallable类实现Callable接口
        * 2，重写call方法（是有返回值的表示多线程执行的结果）
        * 3，创建MyCallable类对象（表示多线程要执行的任务）
        * 4，创建FutureTask的对象（作用管理多线程运行的结果）
        * 5，创建Thread对象，并启动（表示线程）*/
        Mycallable my = new Mycallable();

        FutureTask<Integer> task = new FutureTask<>(my);
        Thread t = new Thread(task);
        t.start();
        Integer i = task.get();
        System.out.println(i);
    }
}

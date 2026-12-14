package 线程池001;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/*线程池代码实现
* 1，创建线程池
* 2，提交任务
* 3，所有任务全部执行完毕，关闭线程池*/
public class test001 {
    /*Executors:线程池工具类通过调用方法返回不同类型的线程池对象
    * public static ExecutorService newCachedThreadPool():创建一个可缓存线程池，线程池中的线程数量可动态变化
    * public static ExecutorService newFixedThreadPool(int nThreads):创建一个固定大小的线程池，线程池中的线程数量固定为nThreads
    * */
    public static void main(String[] args){
        //获取线程池对象
        ExecutorService pool1 = Executors.newCachedThreadPool();//创建线程池对象

        //提交任务
        pool1.submit(new MyRunnable());

        //关闭线程池
        pool1.shutdown();
    }
}

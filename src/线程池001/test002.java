package 线程池001;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/*自定义线程池*/
public class test002 {
    public static void main(String[] args) {
        ThreadPoolExecutor pool =new ThreadPoolExecutor(
                3,//1,核心线程数,不能小于0
                6,//2,最大线程数不能小于零且大于等于核心线程数
                60,//3,空闲线程最大存活时间
                TimeUnit.SECONDS,//4，时间单位
                new ArrayBlockingQueue<>(3),//5,任务队列
                Executors.defaultThreadFactory(),//6,线程工厂
                new ThreadPoolExecutor.AbortPolicy()//7,拒绝策略


        );//自定义线程池已经完成，之后提交任务即可submit


    }
}

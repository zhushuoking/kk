package thread;
/*多线程第二种启动方式--MyRun类*/
public class test002_way2_runnable {
    public static void main(String[] args) {
        /*多线程的第二种启动方式
        * 1，定义一个类去实现Runnable接口
        * 2，重写run方法
        * 3，创建自己的类对象
        * 4，创建Thread类对象，构造方法中传递Runnable接口的实现类对象
        * */
        MyRun my = new MyRun();//创建类对象表示要运行的任务
        Thread t0 = new Thread(my);//创建线程对象，把类对象传进去表示要让线程跑的任务
        Thread t1 = new Thread(my);//创建第二个线程参数还是my表示是同一个任务


        //给线程设置名字
        t0.setName("线程1：");
        t1.setName("线程2：");
        int priority = t0.getPriority();
        t0.setPriority(2);//优先级最小为1
        t1.setPriority(10);//优先级最大为10
        t0.start();
        t1.start();
        //System.out.println("线程1的优先级是："+priority);//默认优先级为5




    }
}

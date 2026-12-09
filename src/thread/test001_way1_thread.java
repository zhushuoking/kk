package thread;
/*多线程--MyThread类*/
public class test001_way1_thread {
        public static void main(String[] args) {
            /*多线程的第一种启动方式：
            * 1，自己定义一个类继承Thread类
            * 2，重写run方法
            * 3，创建子类的对象，并启动线程*/
            MyThread myThread0 = new MyThread();
            MyThread myThread1 = new MyThread();
            myThread0.setName("线程1：");
            myThread1.setName("线程2：");
            myThread0.start();//开启线程0
            myThread1.start();//开启线程1


        }
}

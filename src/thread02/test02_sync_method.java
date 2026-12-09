package thread02;
/*需求：对应MyRun类
 * 某电影院正在上映国产大片共有100张票，而只有三个窗口卖票，请设计一个程序模拟该电影院卖票
 * 利用同步方法完成*/
public class test02_sync_method {
    static void main(String[] args) {
        MyRun run =new MyRun();
        Thread t1 = new Thread(run);
        Thread t2 = new Thread(run);
        Thread t3 = new Thread(run);
        t1.setName("窗口1");
        t2.setName("窗口2");
        t3.setName("窗口3");
        t1.start();
        t2.start();
        t3.start();
    }
}

package thread02;
/*线程安全问题
*
* 对应MyThread类*/
public class test01_thread_issue {
    static void main(String[] args) {
        /*
        需求：
        * 某电影院正在上映国产大片共有100张票，而只有三个窗口卖票，请设计一个程序模拟该电影院卖票
        */
        MyThread t1 = new MyThread();
        t1.setName("窗口001");
        MyThread t2 = new MyThread();
        t2.setName("窗口002");
        MyThread t3 = new MyThread();
        t3.setName("窗口003");
        t1.start();
        t2.start();
        t3.start();

    }
}

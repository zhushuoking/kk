package Thread_practice001;
import 多线程02.MyThread;

import java.util.ArrayList;
import java.util.Collections;

/*抽奖*/
/*有一个奖池，该奖池中放了奖励的金额，该抽奖池中的奖项为
{10，5，20，50，100，200，500，800，2，80，300，700}
创建两个抽奖箱（线程）设置线程名称分别为”抽奖箱1“，”抽奖箱2“
随机从奖池中获取奖项元素并打印在控制台上，格式如下：
        每次抽出一个奖项就打印一个（随机）
        抽奖箱1又产生了一个10元大奖
        抽奖箱2又产生了一个700元大奖
* */
public class practice003 {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<Integer>();
        Collections.addAll(list, 10, 5, 20, 50, 100, 200, 500, 800, 2, 80, 300, 700);
        MyThread_003 my = new MyThread_003(list);
        MyThread_003 my2 = new MyThread_003(list);
        my.setName("抽奖箱1");
        my2.setName("抽奖箱2");
        my.start();
        my2.start();

    }

}

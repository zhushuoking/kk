package Thread_practice001;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Set;

public class MyThread_003 extends Thread{
    static ArrayList<Integer> list;
    MyThread_003(ArrayList<Integer> list){
        this.list = list;
    }



    @Override
    public void run(){
        //1,循环
        //2，同步代码块
        //3，判断
        //4，判断是否到末尾
        while(true){
            synchronized (MyThread_003.class){
                if(list.size() == 0){
                    //奖金抽完的情况
                    System.out.println("奖金已经抽完");
                    break;
                }else{
                    //奖金没有抽完
                    Collections.shuffle(list);
                    Integer prize = list.get(0);//抽奖箱1又产生了一个10元大奖
                    System.out.println(getName()+"又产生了一个"+prize+"元大奖");
                    list.remove(0);//抽出之后删除元素
                }


            }




        }

    }



}

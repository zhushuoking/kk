package Thread_practice001;

import java.util.Random;

public class MyThread_002 extends Thread{
    static double money =100;//共享钱数100元
    static int count = 3;//共享红包个数3个

    //最小中奖金额
    static final double MIN = 0.01;

   @Override
   public void run(){
       //循环
       //同步代码块
       //判断，共享数据是否到了末尾（到了末尾）
       //判断，共享数据是否到了末尾（没有到末尾）


       //同步代码块
       synchronized (MyThread_002.class){
           if(count == 0){
               //红包没有了
               System.out.println(getName()+"没抢到");
           }else{
               //定义一个变量表示中奖金额
               double prize = 0;
               if(count == 1){
                   //红包还剩一个的情况
                   prize = money;
               }else{
                   //红包还剩多个的情况
                   Random r= new Random();
                   double bounds = money - (count - 1) * MIN;
                   prize = r.nextDouble(bounds);
                   if(prize < MIN){
                       prize = MIN;
                   }
               }
               System.out.println(getName()+"抢到了"+prize+"元");
               money -= prize;
               count--;

           }
       }



   }

}

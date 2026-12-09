package thread03_producer_consumer;
/*食客线程*/
public class foodie extends Thread{
    @Override
    public void run(){
        while(true){
            synchronized (Desk.lock){
                if(Desk.count==0){
                    break;//如果食物吃完了就退出循环
                }else{
                    //如果桌子上没有食物，就等待
                    if(Desk.foodFlog == 0){
                        try {
                            Desk.lock.wait();
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }
                    }else{
                        //如果桌子上有了食物，就吃掉食物
                        Desk.count--;
                        System.out.println(getName()+":"+"吃掉第"+Desk.count+"个食物");
                        Desk.lock.notifyAll();
                        Desk.foodFlog = 0;
                    }



                }





            }



        }



    }

}

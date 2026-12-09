package thread03_producer_consumer;
/*厨师线程*/
public class cook extends Thread{
    @Override
    public void run() {
        /*书写顺序：
        * 1，循环
        * 2，同步代码块
        * 3，判断共享数据是否到了末尾
        * 4，判断共享数据是否到了末尾（没到末尾执行核心逻辑）*/
        while (true){
            synchronized (Desk.lock){
                if(Desk.count == 0){
                    break;
                }else{
                    if(Desk.foodFlog == 1){
                        //如果桌子上有食物
                        try {
                            Desk.lock.wait();
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }
                    }else{
                        //桌子上没有食物
                        //做食物
                        System.out.println(getName()+":"+"做了一个食物");
                        //修改桌子状态
                        Desk.foodFlog = 1;

                        //唤醒等待的线程
                        Desk.lock.notifyAll();
                    }



                }
            }


        }


    }

}

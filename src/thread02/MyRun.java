package thread02;

public class MyRun implements Runnable{
    int ticket = 0;
    @Override
    public void run() {
        while(true){
            if (method()) break;
        }

    }

    private synchronized boolean method() {
        if(ticket < 100){
            try{
                Thread.sleep(100);
            }catch (Exception e){
                e.printStackTrace();
            }
            ticket = ticket + 1;
            System.out.println(Thread.currentThread().getName()+"票号为"+ticket);
        }else{
            return true;
        }
        return false;
    }
}

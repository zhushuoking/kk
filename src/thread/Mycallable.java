package thread;

import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

public class Mycallable implements Callable<Integer> {
    @Override
    public Integer call() throws Exception {
        //书写0-100累加的和
        int sum = 0;
        for (int i = 0; i < 100; i++) {
            sum += i;
        }
        return sum;
    }

}

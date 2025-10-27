package ex_concurrency_a;

public class MyCountDownLatch {
    
    private int count;
    
    public MyCountDownLatch(int count) {
        this.count = count;
    }
    
    public synchronized void await() throws InterruptedException {
        if(count != 0) {
            wait();
        }
    }
    
    public synchronized void countDown() {
        this.count--;
        
        if(count == 0) {
            notifyAll();
        }
    }
    
}

package ex02_2;

import javax.swing.JProgressBar;
import ex_concurrency_a.MyCountDownLatch;

public class Download implements Runnable {
    
    JProgressBar balken;
    MyCountDownLatch progressLatch;
    
    public Download(JProgressBar balken, MyCountDownLatch progressLatch) {
        this.balken = balken;
        this.progressLatch = progressLatch;
    }
    
    public void run() {
        System.out.println("Running download");
        for(int i = 0; i < 100; i++) {
            this.balken.setValue(this.balken.getValue() + 1);
            Time.sleep(200);
        }
        
        progressLatch.countDown();
    }
}

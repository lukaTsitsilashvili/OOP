// Buffer.java

import java.util.concurrent.*;

/*
 Holds the transactions for the worker
 threads.
*/
public class Buffer {
	public static final int SIZE = 64;

    private final BlockingQueue<Transaction> q;

    public Buffer() {
        q = new ArrayBlockingQueue<>(SIZE);
    }

    public void put(Transaction transaction) {
        try {
            q.put(transaction);
        }catch(InterruptedException e) {
            Thread.currentThread().interrupt();
            e.printStackTrace();
        }
    }

    public Transaction take(){
        try{
            return q.take();
        }catch(InterruptedException e) {
            Thread.currentThread().interrupt();
            e.printStackTrace();
            return null;
        }
    }

}

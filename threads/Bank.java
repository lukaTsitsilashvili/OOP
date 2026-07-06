// Bank.java

/*
 Creates a bunch of accounts and uses threads
 to post transactions to the accounts concurrently.
*/

import java.io.*;
import java.util.*;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.CountDownLatch;

public class Bank {
	public static final int ACCOUNTS = 20;	 // number of accounts
    private final Transaction nullTrans = new Transaction(-1,0,0);
    private Buffer transactions;
    private CountDownLatch countDownLatch;
    private Account[] accounts;
    private final int initialBalance = 1000;
    /*
	 Reads transaction data (from/to/amt) from a file for processing.
	 (provided code)
	 */
	public void readFile(String file) {
			try {
			BufferedReader reader = new BufferedReader(new FileReader(file));
			
			// Use stream tokenizer to get successive words from file
			StreamTokenizer tokenizer = new StreamTokenizer(reader);
			
			while (true) {
				int read = tokenizer.nextToken();
				if (read == StreamTokenizer.TT_EOF) break;  // detect EOF
				int from = (int)tokenizer.nval;
				
				tokenizer.nextToken();
				int to = (int)tokenizer.nval;
				
				tokenizer.nextToken();
				int amount = (int)tokenizer.nval;
				
				// Use the from/to/amount
				
				// YOUR CODE HERE

                Transaction t = new Transaction(from, to, amount);
                transactions.put(t);
			}
		}
		catch (Exception e) {
			e.printStackTrace();
			System.exit(1);
		}
	}


    class Worker extends Thread {
        @Override
        public void run() {
            while (true) {

                    Transaction t = transactions.take();
                    if (t == null) break;
                    if (t == nullTrans) {
                        countDownLatch.countDown();
                        transactions.put(nullTrans);
                        break;
                    }

                    transfer(t);


            }
        }

        private void transfer(Transaction t) {


            int from  = t.from();
            int to  = t.to();
            int amount = t.amount();
            if(from == to) return;

            int first = Math.min(from, to);
            int second = Math.max(from, to);

            synchronized (accounts[first]) {
                synchronized (accounts[second]) {
                    accounts[from].withdraw(amount);
                    accounts[to].deposit(amount);
                }
            }


        }

    }


	/*
	 Processes one file of transaction data
	 -fork off workers
	 -read file into the buffer
	 -wait for the workers to finish
	*/
	public void processFile(String file, int numWorkers) {
        transactions = new Buffer();
        accounts = new Account[ACCOUNTS];
        countDownLatch = new CountDownLatch(numWorkers);

        createAccoutns();
        for (int i = 0; i < numWorkers; i++) {
            new Worker().start();
        }
        readFile(file);
        transactions.put(nullTrans);
        try{
            countDownLatch.await();
        }catch(InterruptedException e){
            e.printStackTrace();
            Thread.currentThread().interrupt();
        }
        printResults();
	}

    private void createAccoutns(){
        for (int i = 0; i < ACCOUNTS; i++) {
            accounts[i] = new Account(this, i, initialBalance);
        }
    }

    private void printResults() {
        for(int i = 0; i < ACCOUNTS; i++){
            System.out.println(accounts[i].toString());
        }
    }
	
	
	/*
	 Looks at commandline args and calls Bank processing.
	*/
	public static void main(String[] args) {
		// deal with command-lines args
		if (args.length == 0) {
			System.out.println("Args: transaction-file [num-workers [limit]]");
			//System.exit(1);
            return;
		}

        Bank bank = new Bank();
		String file = args[0];
		
		int numWorkers = 1;
		if (args.length >= 2) {
			numWorkers = Integer.parseInt(args[1]);
		}else{
            numWorkers = 1;
        }
		bank.processFile(file, numWorkers);

	}

    public Account getAccount(int i){
        return new Account(accounts[i]);
    }


}


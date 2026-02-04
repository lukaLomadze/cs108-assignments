// Bank.java

/*
 Creates a bunch of accounts and uses threads
 to post transactions to the accounts concurrently.
*/

import java.io.*;
import java.util.*;
import java.util.concurrent.BlockingDeque;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ArrayBlockingQueue;

public class Bank {
	public static final int ACCOUNTS = 20;
	public static final int AMOUNT = 1000;
	private BlockingQueue<Transaction> transactions;
	private CountDownLatch countDownLatch ;
	private Account[] accounts;
	private Transaction lastTransaction;
	private int numWorkers;
	private StringBuilder response;


	private class Worker implements Runnable {
		public void run() {
			while (true) {
                try {
                    Transaction trans = transactions.take();
					if(trans == lastTransaction) break;
					accounts[trans.from].withdraw(trans.amount);
					accounts[trans.to].deposit(trans.amount);
                } catch (InterruptedException e) {throw new RuntimeException(e);
                }finally {
					countDownLatch.countDown();
				}
            }
		}
	}



	public Bank() {
		transactions = new ArrayBlockingQueue<>(10);
		accounts = new Account[ACCOUNTS];
		lastTransaction = new Transaction(-1, 0, 0);
		response = new StringBuilder();
	}
	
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

					transactions.put(new Transaction(from,to,amount));


			}
			for (int i = 0; i < numWorkers; i++) {

					transactions.put(lastTransaction);

			}
		}
		catch (Exception e) {
			e.printStackTrace();
			System.exit(1);
		}
	}

	/*
	 Processes one file of transaction data
	 -fork off workers
	 -read file into the buffer
	 -wait for the workers to finish
	*/
	public void processFile(String file, int numWorkers) throws InterruptedException {
		countDownLatch = new CountDownLatch(numWorkers);
		this.numWorkers=numWorkers;
		for (int i = 0; i < ACCOUNTS; i++) {
			accounts[i]= new Account(this,i,AMOUNT);
		}
		for (int i = 0; i < numWorkers; i++) {
			new Thread(new Worker()).start();
		}

		readFile(file);
		countDownLatch.await();
		response.setLength(0);
		for(int i = 0; i < ACCOUNTS; i++) {
			response.append(accounts[i].toString() + " \n");
		}
	}

	public String getResponse() {
		return response.toString();
	}

	/*
	 Looks at commandline args and calls Bank processing.
	*/
	public static void main(String[] args) throws InterruptedException {
		// deal with command-lines args
		if (args.length == 0) {
			System.out.print("Args: transaction-file [num-workers [limit]]");
			//System.exit(1);
			return;
		}
		
		String file = args[0];
		
		int numWorkers = 1;
		if (args.length >= 2) {
			numWorkers = Integer.parseInt(args[1]);
		}

		Bank bank = new Bank();
		bank.processFile(file, numWorkers);
		System.out.println(bank.getResponse());
	}
}


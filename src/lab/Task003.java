package lab;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class Task003 {
	public static void main(String[] args) throws InterruptedException {
		// shared list
		List<String> sharedList = new CopyOnWriteArrayList<>();
		sharedList.add("Initial-1");
		sharedList.add("Initial-2");

		// writer thread
		Runnable writerTask = () -> {
			String threadName = Thread.currentThread().getName();
			for (int i = 1; i <= 5; i++) {
				String item = threadName + "-Item-" + i;
				sharedList.add(item);
				System.out.println("[Write] " + item);
				try {
					Thread.sleep(40);
				} catch (InterruptedException e) {
					Thread.currentThread().interrupt();
				}
			}
		};

		// reader thread
		Runnable readerTask = () -> {
			String threadName = Thread.currentThread().getName();
			for (int i = 1; i <= 5; i++) {
				System.out.println("[Read - " + threadName + "] Current list: " + sharedList);
				try {
					Thread.sleep(50);
				} catch (InterruptedException e) {
					Thread.currentThread().interrupt();
				}
			}
		};

		Thread writer1 = new Thread(writerTask, "Writer-1");
		Thread writer2 = new Thread(writerTask, "Writer-2");
		Thread reader1 = new Thread(readerTask, "Reader-1");
		Thread reader2 = new Thread(readerTask, "Reader-2");

		// Start threads
		writer1.start();
		writer2.start();
		reader1.start();
		reader2.start();

		// Wait for threads to finish
		writer1.join();
		writer2.join();
		reader1.join();
		reader2.join();
		
		//print results
		System.out.println("\nFinal List Size: " + sharedList.size());
		System.out.println("Final List Contents: " + sharedList);
	}
}
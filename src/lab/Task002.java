package lab;

public class Task002 {
	private static int counter = 0;

	// synchronized method
	private static synchronized void increment() {
		counter++;
	}

	public static void main(String[] args) throws InterruptedException {
		Runnable task = () -> {
			for (int i = 0; i < 100; i++) {
				increment();
			}
		};

		Thread t1 = new Thread(task);
		Thread t2 = new Thread(task);
		Thread t3 = new Thread(task);

		// Start threads
		t1.start();
		t2.start();
		t3.start();

		// Wait for all threads to finish
		t1.join();
		t2.join();
		t3.join();
		
		//print counter
		System.out.println("Final Counter Value: " + counter);
	}
}

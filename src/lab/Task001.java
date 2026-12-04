package lab;

public class Task001 {
 	public static void main(String[] args) {
 	 	
 		// Print 1 to 10
 	 	Thread numberThread = new Thread(() -> {
 	 	 	for (int i = 1; i <= 10; i++)
 	 	 	 	System.out.println("Number: " + i);
 	 	});

 	 	// Print squares of 1 to 10
 	 	Thread squareThread = new Thread(() -> {
 	 	 	for (int i = 1; i <= 10; i++)
 	 	 	 	System.out.println("Square: " + (i * i));
 	 	});

 	 	// Start threads
 	 	numberThread.start();
 	 	squareThread.start();
 	}
}

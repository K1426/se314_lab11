package lab;

import java.util.concurrent.ThreadLocalRandom;

public class Task004 {

	static class BankAccount {
		private int balance;

		public BankAccount(int initialBalance) {
			this.balance = initialBalance;
		}

		// Synchronized deposit
		public synchronized void deposit(String clientName, int amount) {
			balance += amount;
			System.out.printf("[%s] Deposited $%d | New Balance: $%d%n", clientName, amount, balance);
		}

		// Synchronized withdrawal
		public synchronized void withdraw(String clientName, int amount) {
			if (balance >= amount) {
				balance -= amount;
				System.out.printf("[%s] Withdrew  $%d | New Balance: $%d%n", clientName, amount, balance);
			} else {
				System.out.printf("[%s] Declined  $%d (Insufficient funds) | Balance: $%d%n", clientName, amount, balance);
			}
		}

		public synchronized int getBalance() {
			return balance;
		}
	}

	public static void main(String[] args) throws InterruptedException {
		BankAccount sharedAccount = new BankAccount(1000);

		Runnable clientTask = () -> {
			String clientName = Thread.currentThread().getName();
			for (int i = 0; i < 5; i++) {
				// avoid contention across threads
				int amount = ThreadLocalRandom.current().nextInt(50, 301);
				boolean isDeposit = ThreadLocalRandom.current().nextBoolean();

				if (isDeposit) {
					sharedAccount.deposit(clientName, amount);
				} else {
					sharedAccount.withdraw(clientName, amount);
				}

				try {
					Thread.sleep(ThreadLocalRandom.current().nextInt(20, 80));
				} catch (InterruptedException e) {
					Thread.currentThread().interrupt();
				}
			}
		};

		Thread client1 = new Thread(clientTask, "Client-1");
		Thread client2 = new Thread(clientTask, "Client-2");
		Thread client3 = new Thread(clientTask, "Client-3");

		client1.start();
		client2.start();
		client3.start();

		client1.join();
		client2.join();
		client3.join();

		System.out.println("\nAll transactions complete.");
		System.out.println("Final Account Balance: $" + sharedAccount.getBalance());
	}
}

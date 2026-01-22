package BasicPrograms.DemoMaven;

public class ATMWithdrawl {
	
		int balance;
		ATMWithdrawl(int balance){
			this.balance= balance;
		}
		void withdraw(int amount) {
			if(amount < 0) {
				throw new ArithmeticException("Enter Only positive number");
			}
			if(amount > balance) {
				throw new ArithmeticException("insufficient Balance");
			}
			balance=balance-amount;
		}
	}
	
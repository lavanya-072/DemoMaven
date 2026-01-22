package BasicPrograms.DemoMaven;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
public class Atmwithdrawltest {

	
		@Test
		void testSufficientBalance() {
			ATMWithdrawl obj1=new ATMWithdrawl(5000);
			obj1.withdraw(4000);
			assertEquals(1000, obj1.balance);
		}

		
	}



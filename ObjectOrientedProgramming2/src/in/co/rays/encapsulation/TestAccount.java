package in.co.rays.encapsulation;

public class TestAccount {

	
	public static void main(String[] args) {
		
		Account ac = new Account();
		
		ac.setAccountType("current");
		ac.setBalance(1950.22);
		ac.setNumber("435216");
		
		System.out.println(ac.getAccountType());
		System.out.println(ac.getBalance());
		System.out.println(ac.getNumber());
		
	}
	
}

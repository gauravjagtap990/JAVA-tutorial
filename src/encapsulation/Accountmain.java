package encapsulation;

public class Accountmain {

	public static void main(String[] args) {
		Account acc=new Account();
		
		//acc.setAccount(500000);
		acc.setAccount(5000);
		acc.setAccname("John");
		acc.setBalance(1000.60);
		System.out.println(acc.getAccount());
		System.out.println(acc.getAccname());
		System.out.println(acc.getBalance());

	}

}

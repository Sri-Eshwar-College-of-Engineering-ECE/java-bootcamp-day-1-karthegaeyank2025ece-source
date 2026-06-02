
public class BankAccount {
	int balance;
	void deposite()
	{
		int dep=2000;
		int total=balance+dep;
		System.out.println("The final balance is:"+total);
	}
	public static void main(String[] args)
	{
		BankAccount b=new BankAccount();
		b.balance=10000;
		b.deposite();
	}

}

package payment;

public class NetBanking extends Pay {
	@Override
	public void Pay(double amount)
	{
		System.out.println("net banking Payment Successfully");
		System.out.println("Amount Paid"+amount);
	}
}

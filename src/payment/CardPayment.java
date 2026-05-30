package payment;

public class CardPayment extends Pay{
	@Override
	public void Pay(double amount)
	{
		System.out.println("Card Payment Successfully");
		System.out.println("Amount Paid"+amount);
	}

}

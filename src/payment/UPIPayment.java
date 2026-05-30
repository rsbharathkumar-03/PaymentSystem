package payment;

public class UPIPayment extends Pay {
@Override
public void Pay(double amount)
{
	System.out.println("UPI Payment Successfully");
	System.out.println("Amount paid:"+amount);
}
}

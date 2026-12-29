package Workshop5;

public class Task5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Payment p1 = new CreditCardPayment();
		Payment p2 = new PayPalPayment();
		Payment p3 = new Esewa();
		Payment p4 = new Khalti();
		
	    PaymentService service1 = new PaymentService(p1);
	    PaymentService service2 = new PaymentService(p2);
	    PaymentService service3 = new PaymentService(p3);
	    PaymentService service4 = new PaymentService(p4);
	    
        service1.makePayment(1000);
        service2.makePayment(2000);
        service3.makePayment(1500);
        service4.makePayment(2500);	
	}
}
	
interface Payment{
	void transferAmount(double amount);
}

//--------Credit Card Payment----------

class CreditCardPayment implements Payment{
		public void transferAmount(double amount) {
			System.out.println("Credit card transferred:" + amount);
		}
}

//---------PayPal Payment-------
class PayPalPayment implements Payment{
	public void transferAmount(double amount) {
		System.out.println("Paypal transferred:" + amount);
	}
}

//---------Esewa Payment---------
class Esewa implements Payment{
	public void transferAmount(double amount) {
		System.out.println("Esewa transferred:" + amount);
	}
}

//--------Khalti Payment----------
class Khalti implements Payment{
	public void transferAmount(double amount) {
		System.out.println("Khalti transferred:" + amount);
	}
}

//---------Payment Processing Service-----------
class PaymentService{
	private Payment payment;
	
	PaymentService(Payment payment){
		this.payment = payment;
	}
	
	public void makePayment(double amount) {
		payment.transferAmount(amount);
	}
}





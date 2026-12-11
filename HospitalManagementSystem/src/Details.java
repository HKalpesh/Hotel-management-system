public class Details {
	String name; 
	int age ;
	long number ;
	
	Details(String name, int age  , long number){
		this.name=name;
		this.age=age;
		this.number=number;
	}

	
}
class Doctor extends Details{
	String specialist ;
	Doctor(String name, int age, long number,String specialist) {
		super(name, age, number);
		this.specialist=specialist;
	}
	public void doctorInfo() {
		System.out.println("name: "+this.name+"\nage: "+this.age+"\nnumber: "+this.number+"\nSpcialist: "+this.specialist);
	}
	
}
class Patient extends Details{
	String healthIssue;
	String situation;
	int billing;
	boolean isBillPaid;
	Patient(String name, int age, long number,String healthIssue,String situation) {
		super(name, age, number);
		this.healthIssue=healthIssue;
		this.situation=situation;
		this.billing=0;
		this.isBillPaid=false;
		
	}
	
	public void patient() {
	System.out.println("name: "+this.name+"\nage: "+this.age+"\nnumber: "+this.number+"\nHealth Issue: "+this.healthIssue+"\nsitutaion: "+this.situation+"\nbillpayment: "+this.billing+"\npayment status: "+this.isBillPaid);
	
	}
	
	public void bookAppointment() {
		int consultationFee =500;
		this.situation="Appointment";
		this.billing+=consultationFee;
		this.isBillPaid=false;
		System.out.println("Appointment booked for: "+this.name+" charge for the appointment is: $"+consultationFee);
	}
	
	public void emergency() {
		int consultationFee =1000;
		this.situation="Emergency";
		this.billing+=consultationFee;
		this.isBillPaid=false;
		System.out.println("emergency ward confirmed for: "+this.name+" charge for the emergency ward is: $"+consultationFee);
	}
	
	public void billPayment(int amountPaid) {
		
		if (this.billing==0) {
			System.out.println("there is no pending amount for patient:"+this.name);
			this.isBillPaid=true;
		} 
		else if(amountPaid<=0 || amountPaid>this.billing) {
			System.out.println("the amount enter is not the a valid amount");
		}
		
		else {
			this.billing-=amountPaid;
			if (this.billing==0) {
				isBillPaid=true;
				System.out.println("bill payment done successfully");
			}
			else {
				System.out.println("the amount you paid is: $"+amountPaid+" remaining balance: $"+this.billing);
				this.isBillPaid=false;
			}
			
		}
		System.out.println("thankyou visit again");
	}
	
	
	
	
}
	
package BankModule;

public class main {

	public static void main(String[] args) {
		bank  a1 = new bank(4101,"Sathish",100,"sathish@gamil.com","9342897375");
		a1.deposit(100);
		a1.witdraw(150);
		a1.deleteAcount();
		a1.witdraw(150);
	}

}

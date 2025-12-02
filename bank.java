package BankModule;
import java.util.*;
public class bank {
	private int acountno;
	private String name;
	private double balance;
	private String email;
	private String phone;
	
	bank(int acountno,String name, double balance, String email, String phone) {
		this.acountno = acountno;
		this.name = name;
		this.balance = balance;
		this.email = email;
		this.phone = phone;
	}
	
	public void deposit(int money) {
		if(this.name == null) System.out.println("Acount not found");
		else {
			this.balance += money;
			System.out.println("Deposit money sucessful, New balance is "+ this.balance);
		}
		
	}
	
	public void witdraw(int money) {
		if(this.name == null) System.out.println("Acount not found");
		else if(this.balance < 0 || money > this.acountno) System.out.println("Withdraw unsucessful you balance is "+ this.balance);
		else {
			this.balance -= money;
			System.out.println("withdraw money sucessfully your balance is "+ this.balance);
		}
	}
	
	public void deleteAcount() {
		this.acountno = 0;
	    this.name = null;
	    this.balance = 0;
	    this.email = null;
	    this.phone = null;

	    System.out.println("Account deleted successfully!");
	}
	
	public void acountInfo() {
		System.out.println("Acount Number : "+ this.acountno);
		System.out.println("Acount Name : "+ this.name);
		System.out.println("Acount Email : " + this.email);
		System.out.println("Acount phone : " + this.phone);
		System.out.println("Acount Balance : " + this.balance);
	}
	public int getAcountno() {
		return acountno;
	}
	public void setAcountno(int acountno) {
		this.acountno = acountno;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public double getBalance() {
		return balance;
	}
	public void setBalance(double balance) {
		this.balance = balance;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPhone() {
		return phone;
	}
	public void setPhone(String phone) {
		this.phone = phone;
	}
}

package main;

import java.time.LocalDate;

public class Order 
{
	private String orderID;
	private String cname;
	private	LocalDate d;
	private String contact;
	private Sneaker sneakertype;
	private int odquantity;
	private int inventory;
	
	
	public Order(String orderID, String cname, String contact, Sneaker sneakertype, int odquantity,LocalDate d
			,int inventory) {
		super();
		this.orderID = orderID;
		this.cname = cname;
		this.contact = contact;
		this.sneakertype = sneakertype;
		this.odquantity = odquantity;
		this.d=d;
		this.inventory=inventory;
	}


	public String getOrderID() {
		return orderID;
	}


	public void setOrderID(String orderID) {
		this.orderID = orderID;
	}


	public String getCname() {
		return cname;
	}


	public void setCname(String cname) {
		this.cname = cname;
	}


	public LocalDate getD() {
		return d;
	}


	public void setD(LocalDate d) {
		this.d = d;
	}


	public String getContact() {
		return contact;
	}


	public void setContact(String contact) {
		this.contact = contact;
	}


	public Sneaker getSneakertype() {
		return sneakertype;
	}


	public void setSneakertype(Sneaker sneakertype) {
		this.sneakertype = sneakertype;
	}


	public int getOdquantity() {
		return odquantity;
	}


	public void setOdquantity(int odquantity) {
		this.odquantity = odquantity;
	}


	public int getInventory() {
		return inventory;
	}


	public void setInventory(int inventory) {
		this.inventory = inventory;
	}



	
	

}

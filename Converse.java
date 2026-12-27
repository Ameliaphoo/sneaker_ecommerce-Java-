package main;

public class Converse implements Sneaker
{
	String itemID;
	String brandName;
	String color;
	String gender;
	String age;
	String size;
	int quantity;
	double price;
	
	
	public Converse(String itemID, String brandName, String color, String gender, String age, String size, int quantity,
			double price) {
		super();
		this.itemID = itemID;
		this.brandName = brandName;
		this.color = color;
		this.gender = gender;
		this.age = age;
		this.size = size;
		this.quantity = quantity;
		this.price = price;
	}


	@Override
	public String itemID() {
		// TODO Auto-generated method stub
		return itemID;
	}


	@Override
	public String brandName() {
		// TODO Auto-generated method stub
		return brandName;
	}


	@Override
	public String color() {
		// TODO Auto-generated method stub
		return color;
	}


	@Override
	public String getGender() {
		// TODO Auto-generated method stub
		return gender;
	}


	@Override
	public String getAge() {
		// TODO Auto-generated method stub
		return age;
	}


	@Override
	public String getSize() {
		// TODO Auto-generated method stub
		return size;
	}


	@Override
	public int getQuantity() {
		// TODO Auto-generated method stub
		return quantity;
	}


	@Override
	public double getPrice() {
		// TODO Auto-generated method stub
		return price;
	}


	@Override
	public void setColor(String color) {
		this.color=color;
		
	}


	@Override
	public void setGender(String gender) {
		this.gender=gender;
		
	}


	@Override
	public void setSize(String size) {
		this.size=size;
	}


	@Override
	public void setPrice(double price) {
		this.price=price;
		
	}


	@Override
	public void setQuantity(int quantity) {
		this.quantity=quantity;
	}


	@Override
	public void setAge(String age) {
		this.age=age;
	}
	
	

	
}

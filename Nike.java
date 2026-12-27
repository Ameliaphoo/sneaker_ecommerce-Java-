package main;

public class Nike implements Sneaker
{
	String itemID;
	String brandName;
	String color;
	String gender;
	String age;
	String size;
	int quantity;
	double price;
	

	public Nike(String itemID, String brandName, String color, String gender, String age, String size, int quantity,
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
		return itemID;
	}

	@Override
	public String brandName() {
	
		return brandName;
	}

	@Override
	public String getGender() {
		
		return gender;
	}

	@Override
	public String getAge() {
		
		return age;
	}

	@Override
	public String getSize() {
		
		return size;
	}

	@Override
	public int getQuantity() {
	
		return quantity;
	}

	@Override
	public double getPrice() {
		
		return price;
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

	@Override
	public String color() {
		// TODO Auto-generated method stub
		return color;
	}

	@Override
	public void setColor(String color) {
		this.color=color;
	}
	

	
	

	


}

package main;

public interface Sneaker 
{
	String itemID();
	String brandName();
	String color();
	String getGender();
	String getAge();
	String getSize();
	int getQuantity();
	double getPrice();
	void setColor(String color);
	void setGender(String gender);
	void setSize(String size);
	void setPrice(double price);
	void setQuantity(int quantity);
	void setAge(String age);
}

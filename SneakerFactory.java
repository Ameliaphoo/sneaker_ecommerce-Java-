package main;

import java.util.ArrayList;

public class SneakerFactory

{
	static ArrayList<Sneaker> sneaker;
	public SneakerFactory()
	{
		sneaker=new ArrayList<Sneaker>();
	}
	
	
	public static Sneaker getSneaker(String itemID, String brandName, String color, String gender, String age, String size, int quantity,
			double price)
	{
		if(brandName.equalsIgnoreCase("Nike"))return new Nike(itemID, brandName,  color,  gender,  age,  size,  quantity,
			 price);
		else if(brandName.equalsIgnoreCase("Adidas"))return new Adidas(itemID, brandName,  color,  gender,  age,  size,  quantity,
			 price);
		else if(brandName.equalsIgnoreCase("Puma")) return new Puma(itemID, brandName,  color,  gender,  age,  size,  quantity,
				price);
		else if(brandName.equalsIgnoreCase("Reebok")) return new Reebok(itemID, brandName,  color,  gender,  age,  size,  quantity,
				price);
		else if(brandName.equalsIgnoreCase("Converse")) return new Converse(itemID, brandName,  color,  gender,  age,  size,  quantity,
				price);
		else return null;
	}
	
	
		
	
	
	
	
	
	
	
		
	
	
	

}

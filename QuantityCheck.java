package main;

import java.util.Scanner;

public class QuantityCheck 
{
	Scanner sc=new Scanner(System.in);
	static int inventory;
		
	public boolean checkQuantity(String sid,int oqty)
	{
		
		boolean found=false;
		for(Sneaker s:SneakerFactory.sneaker)
		{
			if(s.itemID().equalsIgnoreCase(sid)&&s.getQuantity()>=oqty)
			{
				System.out.println("\"Dear customer, Your order item is \" ");
				System.out.println("========================================");
				System.out.printf("%-12s %-10s %-12s %-15s %-12s%-10s %-10s\n",s.itemID(),s.brandName(),s.color(),
						s.getGender(),s.getAge(),s.getSize(),s.getPrice());
				System.out.println("Please continue to fill your information");
				System.out.println("*********************************************");
				inventory=s.getQuantity()-oqty;
				found=true;
			}
		}
		if(!found)
			System.out.println("This brand name is not instock");
		
		return found;
	}

}

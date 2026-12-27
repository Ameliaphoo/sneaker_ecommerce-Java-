package main;

import java.time.LocalDate;
import java.util.Scanner;
import java.util.regex.Pattern;

public class Facade_Sneaker 
{
	static int count=0;
	int invent;
	private ItemCheck itemcheck;
	private QuantityCheck quantitycheck;
	private SneakerType customerinfo;
	static Scanner sc=new Scanner(System.in);
	
	
	
	public Facade_Sneaker()
	{
		this.itemcheck=new ItemCheck();
		this.quantitycheck=new QuantityCheck();
		this.customerinfo=new SneakerType();
	}
	
	
	 public boolean CheckContactNumber(String contact)throws Exception
	  {
	    if (Pattern.matches("09[\\d]{7,9}", contact))
	      return true;
	    else
	      throw new Exception("Your Contact Number is incorrect, eg. 09886055193");
	  }

	public void purchaseItem()
	{
		String Oid="Order";
		System.out.print("Enter the sneaker brand :  ");
		String brand=sc.next();
	
		if(itemcheck.checkSneaker(brand))
		{	
			String contact=null;
			
			System.out.print("Enter the sneaker ID" );
			String sID=sc.next();
			
			System.out.print("Enter the quantity: " );
			int oqty=sc.nextInt();
			//checking by quantity
			if(quantitycheck.checkQuantity(sID, oqty))
			{
				LocalDate date=LocalDate.now();
				System.out.print("Enter the customer name:  " );
				String cname=sc.next();
			
				sc.nextLine();
				boolean phnostatus= false;
			    while(!phnostatus)
			    {
			    try 
			      {
			      System.out.println("Enter Customer phone Number: ");
			      contact = sc.next();
			      
			      if (CheckContactNumber(contact))
			        phnostatus = true;  
			    }
			    catch (Exception ex)
			    {
			      System.out.println(ex.getMessage());
			    }
			  }
				Sneaker stype=customerinfo.viewSneakerType(sID);
				Oid=Oid+ ++count;
				invent=quantitycheck.inventory;
				Order o=new Order(Oid,cname,contact,stype,oqty,date,invent);
				CustomerOperation.order.add(o);
			}	
			
			//CustomerInfo and Sneaker Info
		
			System.out.println("Order Step is successfully completed");
			
		}
		
	
	}

}

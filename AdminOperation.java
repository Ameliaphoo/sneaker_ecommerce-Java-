package main;

import java.util.*;
import java.util.regex.Pattern;


public class AdminOperation extends AdminInterface
{
		static Scanner sc=new Scanner(System.in);
		

		 public boolean Checkage(String age)throws Exception
		  {
		    if (Pattern.matches("[aA]dult||[tT]oddler", age))
		      return true;
		    else
		      throw new Exception("Your age input is incorrect, eg. Adult or Toddler");
		  }
		 
		 public boolean Checksize(String size)throws Exception
		  {
		    if (Pattern.matches("3[0-9]|4[0-2]", size))
		      return true;
		    else
		      throw new Exception("Your size input is incorrect, eg. 30-42");
		  }
		 
		 
		 public boolean Checkgender(String gender)throws Exception
		  {
		    if (Pattern.matches("[fF]emale||[mM]ale", gender))
		      return true;
		    else
		      throw new Exception("Your gender input is incorrect, eg. Male or Female");
		  }


	@Override
	public void welcomeAdmin() {
		try
		{
		System.out.println("Welcome Admin Page of Online Sneaker Store");
		System.out.println("******************************************");
		System.out.println("1. Store the sneakers information. ");
		System.out.println("2. View the sneakers information. ");
		System.out.println("3. View the order information of the sneakers");
		System.out.println("4. Logout");
		
		System.out.print("Choose admin option : ");
		
		int option=sc.nextInt();
		System.out.println("*************************************");
		System.out.println();
		
		switch(option)
		{
		case 1:storeSneaker();break;
		case 2:viewSneakerInfo();break;
		case 3:viewSneakerOrder();break;
		case 4:logOut();break;
		default:System.out.println("Invalid admin option,must be enter 1-4");
			}
		
		
		welcomeAdmin();
		}
		catch(InputMismatchException e)
		{
			System.out.println("wrong input, must be integer data, 1-4");
		}
	}

	
	//adding Sneaker to the Store
	@Override
	public void storeSneaker() 
	{
		char ch;
		String age = null;
		String size=null;
		String gender=null;
		do
		{
			System.out.println("Dear Admin, Please add the information of the sneaker here");
			System.out.println("***********************************************************");
			System.out.println();
			
			System.out.print("Enter the ID: ");
			String id=sc.next();
			
			System.out.print("Enter the brand Name: ");
			String brand=sc.next();
			
			System.out.print("Enter the color: ");
			String color=sc.next();
			
			//gender status
			boolean genderstatus= false;
		    while(!genderstatus)
		    {
		    try 
		      {
		      System.out.print("Enter gender: ");
		      gender = sc.next();
		      
		      if (Checkgender(gender))
		        genderstatus = true;  
		    }
		    catch (Exception ex)
		    {
		      System.out.println(ex.getMessage());
		    }
		    }
		    
		    
			//age status 
		    boolean agestatus= false;
		    while(!agestatus)
		    {
		    try 
		      {
		      System.out.print("Enter age: ");
		      age = sc.next();
		      
		      if (Checkage(age))
		        agestatus = true;  
		    }
		    catch (Exception ex)
		    {
		      System.out.println(ex.getMessage());
		    }
		   }
		    
		    //size status
		    boolean sizestatus= false;
		    while(!sizestatus)
		    {
		    try 
		      {
		      System.out.print("Enter size: ");
		      size = sc.next();
		      
		      if (Checksize(size))
		        sizestatus = true;  
		    }
		    catch (Exception ex)
		    {
		      System.out.println(ex.getMessage());
		    }
		   }
			
			System.out.print("Enter the quantity:  ");
			int quantity=sc.nextInt();
			
			System.out.print("Enter the price:  ");
			double price=sc.nextDouble();
			
			System.out.println("New Sneaker Information is stored successfully");
			System.out.println("*********************************************");
			System.out.println();
			
			System.out.print("Do you want to store another item? (Y/N)");
			System.out.println();
			
			ch=sc.next().charAt(0);
			
			if(brand.equalsIgnoreCase("Nike")||(brand.equalsIgnoreCase("Adidas"))||(brand.equalsIgnoreCase("Converse"))
					|| (brand.equalsIgnoreCase("Puma"))|| (brand.equalsIgnoreCase("Rebook")))
			{
				Sneaker sn=SneakerFactory.getSneaker(id, brand, color, gender, age, size, quantity, price);
				SneakerFactory.sneaker.add(sn);
			}
			else
			{
				System.out.println("Please check again your input again!!!!");
				
			}		
		}while(ch=='Y');
		
		
	}//End

	
	//viewing the information
	@Override
	public void viewSneakerInfo() 
	{
		System.out.printf("%-12s %-10s %-12s %-15s %-12s %-10s %-12s %-10s\n","ID", "brand","Color","Gender"
				,"Age", "Size", "Quantity","Price");
		
		for(Sneaker s: SneakerFactory.sneaker)
		{
			System.out.printf("%-12s %-10s %-12s %-15s %-12s %-10s %-12s %-10s\n",s.itemID(),s.brandName(),s.color(),
					s.getGender(),s.getAge(),s.getSize(),s.getQuantity(),s.getPrice());
			
		}
	}

	@Override
	public void viewSneakerOrder() 
	{
		if(CustomerOperation.order.size()>0)
		{
			System.out.printf("%-8s %-8s %-12s %-15s %-14s %-8s %-8s %-8s %-8s %-8s %-12s %-12s %-12s %-8s \n",
					"OrderId","Name","Conatact","ODate","Sneaker_id","brand","color","gender","age","size",
					"quantity","inventory","unit-Price","Total");
			for(Order o:CustomerOperation.order)
			{
				System.out.printf("%-8s %-8s %-12s %-15s %-14s %-8s %-8s %-8s %-8s %-8s %-12s %-12s %-12s %-8s \n",
				o.getOrderID(),o.getCname(),o.getContact(),o.getD(),o.getSneakertype().itemID(),o.getSneakertype().brandName(),
				o.getSneakertype().color(),o.getSneakertype().getGender(),o.getSneakertype().getAge(),o.getSneakertype().getSize(),
				o.getOdquantity(),o.getInventory(),o.getSneakertype().getPrice(),o.getOdquantity()*o.getSneakertype().getPrice());
				
			}
		}
		
	}

	@Override
	public void logOut() {
		Main.login.WelcomeUser();
		
	}

}

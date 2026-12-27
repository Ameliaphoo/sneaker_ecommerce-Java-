package main;
import java.util.*;
import java.util.regex.Pattern;

public class CustomerOperation extends CustomerInterface
{
	
	static Scanner sc= new Scanner(System.in);
	 static ArrayList<Order> order=new ArrayList<Order>();	
	 Facade_Sneaker facade=new Facade_Sneaker();
	 
	

	@Override
	public void welcomeCustomer() {
	
	try {
		
		sc.nextLine();
		System.out.println("Dear Customer, welcome to our Online Snekaer Store.");
		System.out.println("***************************************************");
		System.out.println("1. View Sneaker Information");
		System.out.println("2. Search Sneaker");
		System.out.println("3. Order Sneaker");
		System.out.println("4. View Order Information");
		System.out.println("5. Update Order Information");
		System.out.println("6. Deleter Order Information");
		System.out.println("7. Logout");
		System.out.print("Dear customer, please choose your option:  ");
		
		int option=sc.nextInt();
		
		switch(option)
		{
		case 1:viewSneaker();break;
		case 2:searchSneaker();break;
		case 3:orderSneaker();break;
		case 4:viewOrder();break;
		case 5: updateOrderInfo();break;
		case 6: deleteOrder();
		case 7:logOut();
		default:System.out.println("Invalid admin option,must be enter 1-7");
		}
		
		welcomeCustomer();
		
		}
		catch(InputMismatchException e)
		{
		System.out.println("wrong input, must be integer data, 1-7");
		}
		
}
	

	@Override
	public void viewSneaker() {
		
		Comparator cmp=Comparator.comparing(Sneaker:: itemID);
		Collections.sort(SneakerFactory.sneaker,cmp);
		
		System.out.printf("%-12s %-10s %-12s %-15s %-12s %-10s %-10s\n","ID", "brand","Color","Gender"
				,"Age", "Size","Price");
		
		for(Sneaker s: SneakerFactory.sneaker)
		{
			System.out.printf("%-12s %-10s %-12s %-15s %-12s %-10s %-10s\n",s.itemID(),s.brandName(),s.color(),
					s.getGender(),s.getAge(),s.getSize(),s.getPrice());
			
		}
		
	
	}

	@Override
	public void searchSneaker() 
	{
		
		System.out.print("Enter the brand name of sneaker");
		String sbrand=sc.next();
		System.out.printf("%-12s %-10s %-12s %-15s %-12s %-10s %-10s\n","ID", "brand","Color","Gender"
				,"Age", "Size","Price");
		System.out.println("***********************************************");
		boolean flag=false;
		for(Sneaker s:SneakerFactory.sneaker)
		{
			if(s.brandName().equalsIgnoreCase(sbrand))
			{	
				System.out.printf("%-12s %-10s %-12s %-15s %-12s %-10s %-10s\n",s.itemID(),s.brandName(),s.color(),
					s.getGender(),s.getAge(),s.getSize(),s.getPrice());
					flag=true;
			}
		}
		
		if(!flag)
		{
			System.out.println("Brand name is not found");
		}
		
	}

	@Override
	public void orderSneaker()
	{
		facade.purchaseItem();
		
	}
	@Override
	public void viewOrder() 
	{
	
		sc.nextLine();
		System.out.print("Enter the booking customer name  :");
		String cname=sc.next();
	boolean found=false;
		
		for(Order o:CustomerOperation.order)
		{
			if(o.getCname().equalsIgnoreCase(cname))
			{
				
				System.out.printf("%-15s%-20s\n",o.getOrderID(),o.getCname());
				System.out.println("Contact   =  "+o.getContact());
				System.out.println("Order date = "+o.getD());
				System.out.println("Sneaker Id =  "+o.getSneakertype().itemID());
				System.out.println("Sneaker brand= "+o.getSneakertype().brandName());
				System.out.println("Sneaker color= "+o.getSneakertype().color());
				System.out.println("Gender     =  "+o.getSneakertype().getGender());
				System.out.println("Age        =  "+o.getSneakertype().getAge());
				System.out.println("Size       =  "+o.getSneakertype().getSize());
				System.out.println("Quantity   =   "+o.getOdquantity());
				System.out.println("Unit Price =   "+o.getSneakertype().getPrice());
				System.out.println("================================================");
				System.out.println("Grand Total Price = "+((o.getOdquantity()*o.getSneakertype().getPrice())));
				System.out.println("From January 25 to February, Summer promotion time Total Pirce is : "+o.getOdquantity()
				*o.getSneakertype().getPrice()*0.9);
				System.out.println(" ");	
				
				found=true;
				
			}
		}
		if(!found)
		{
			System.out.println("Customer name does not exist in the order list");
		}
		
	
		
	}

	@Override
	public void updateOrderInfo() 
	{
		viewOrder();
		boolean found=false;
		sc.nextLine();
		System.out.print("Enter the Upadate Order id");
		String uoid=sc.next();
		
		for(Order o:order)
		{
			if(o.getOrderID().equalsIgnoreCase(uoid))
			{
				System.out.print("Enter update quantity of sneaker");
				int qty=sc.nextInt();
				o.setOdquantity(qty);
				System.out.println("Update Successfully");
				found=true;
				break;
			}
		}
		if(!found)
		{
			System.out.println("Order id does not exist in the sytem");
		}
		
	}

	@Override
	public void deleteOrder() 
	{
		viewOrder();
		boolean found=false;
		System.out.print("Enter delete order id: ");
		String doid=sc.next();
		
		for(Order o:order)
		{
			if(o.getOrderID().contentEquals(doid))
			{
				order.remove(o);
				System.out.println("Delete successfully");
				found=true;
				break;
			}
		}
		
		if(!found)
		{
			System.out.println("Delet order id does not exist in the sytem");
		}
		
	}

	@Override
	public void logOut() 
	{
		Main.login.WelcomeUser();
	}

}

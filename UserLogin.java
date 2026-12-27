package main;
import java.util.InputMismatchException;
import java.util.Scanner;
public class UserLogin 
{
	Scanner sc=new Scanner(System.in);
	 AdminOperation adminoper;
	CustomerOperation custoper;
	SneakerFactory factory;
	
	
	public  UserLogin()
	{
		adminoper=new AdminOperation();
		custoper=new CustomerOperation();	
		factory=new SneakerFactory();
		SneakerFactory.sneaker.add(new Adidas("S01","Adidas","white","Female","Adult","36",10,120));
		SneakerFactory.sneaker.add(new Puma("S02","Puma","white","Male","Adult","39",10,120));
		SneakerFactory.sneaker.add(new Nike("S03","Nike","black","Female","Adult","36.5",10,120));
		SneakerFactory.sneaker.add(new Adidas("S04","Adidas","pink","Female","Adult","36.5",10,120));
		SneakerFactory.sneaker.add(new Converse("S05","Converse","grey","Female","Adult","36.5",10,120));
		SneakerFactory.sneaker.add(new Reebok("S06","Reebok","white","Female","Adult","36.5",10,120));
		SneakerFactory.sneaker.add(new Reebok("S07","Reebok","blue","Female","Adult","36.5",10,120));
	}

	public void WelcomeUser()
	{
		char ch;
	do{
		try{
			System.out.println("Welcome to Online Sneaker Store.");
		
			System.out.println("1. Admin User");
			System.out.println("2. Customer User");
			System.out.println("3. Exit");
			
			System.out.print("Choose User:  ");
			int user=sc.nextInt();
		
		switch(user)
		{
		case 1:
				
				AdminUser();break;
		case 2:
				
				CustomerUser();break;
		case 3:
				Exit();break;
		default:
				System.out.println("Invalid menu option");

		}
		}
		catch(InputMismatchException e)
		{
			System.out.println("wrong input, must be integer data");
		}
		
		System.out.print("Do another menu option Y/N?");
		 ch=sc.next().charAt(0);	
		}while(ch=='Y');

	}
	
	
	private void AdminUser() {
		sc.nextLine();
		System.out.print("Enter Admin User Name :  ");
		String admin=sc.nextLine();
		
		System.out.print("Enter Admin Password  :  ");
		String pwo=sc.next();
		
		if(admin.equals("Admin")&& pwo.equals("admin123"))
		{
			System.out.println("Admin Login Successful");
			adminoper.welcomeAdmin();
			
		}
		else {
			System.out.println("Invalid admin username and password");
			AdminUser();
		}
		
	}
	
	private void CustomerUser() 
	{	sc.nextLine();
		System.out.print("Enter Customer User Name :  ");
		String custom=sc.nextLine();
		
		
		System.out.print("Enter Customer Password  :  ");
		String cpwo=sc.nextLine();
		
		if(custom.equals("Customer")&& cpwo.equals("customer123"))
			{
				System.out.println("Customer Login Successful");
				custoper.welcomeCustomer();
			}
		else {
			System.out.println("Invalid customer username and password");
			CustomerUser();
			}
		
	}
	
	private void Exit() 
	{
		System.out.println("Thank you very much for purchasing from our online sneaker store.");  
		System.exit(0);
		
	}

}

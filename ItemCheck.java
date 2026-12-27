package main;
public class ItemCheck 
{
	
	public boolean checkSneaker(String brand)
	{
		boolean found=false;
		for(Sneaker s:SneakerFactory.sneaker)
		{
			if(s.brandName().equalsIgnoreCase(brand))
			{
				System.out.printf("%-12s %-10s %-12s %-15s %-12s%-12s %-10s %-10s\n",s.itemID(),s.brandName(),s.color(),
						s.getGender(),s.getAge(),s.getSize(),s.getQuantity(),s.getPrice());
				found=true;
			}
		}
		if(!found)
			System.out.println("This brand name is not instock");
		
		return found;
	}

}

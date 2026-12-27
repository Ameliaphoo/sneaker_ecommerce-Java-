package main;

public class SneakerType 
{
	public Sneaker viewSneakerType(String sID)
	{
		Sneaker s1=null;
		for(Sneaker s:SneakerFactory.sneaker)
		{
			if(s.itemID().equalsIgnoreCase(sID))
			{
				s1=s;
				
				
				break;
			}
		}
		return s1;
	}

}

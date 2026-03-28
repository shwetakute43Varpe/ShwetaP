package genericUtility;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

public class JavaUtility {

	public String toGetReqDate(int days)
	{
		Date date = new Date();
		SimpleDateFormat sim = new SimpleDateFormat("dd-MM-yyyy");
		sim.format(date);
		Calendar cal= sim.getCalendar();
		cal.add(Calendar.DAY_OF_MONTH, days);
		String datereq = sim.format(cal.getTime());
		return datereq;//converting method return type, void to string
	}
	
	//used for unique name but here not using our campaign name bz not accepting integer
	public int togetRandomCount()
	{
		Random rand= new Random(500);
		int randcount = rand.nextInt();
		return randcount;//converting method return type, void to string
	}
	
	//Random value in alphabets we can used for our campaign name
	//Automatically passing unique name with concatenation
	
	public char randomAlphabets()
	{
		char letter;
		Random rand= new Random();
		if(rand.nextBoolean())
		{
			letter= (char)('a'+rand.nextInt(26));//if it in small letter,'a' taking ASCII  value, 26 upto 26 albhabets, b,c,d...
						
		}
		else
		{
			letter= (char)('A'+rand.nextInt(26));	//if it is in capital leeter'A' taking ASCII  value, 26 upto 26 albhabets, b,c,d...
		}
		return letter;//this letter pass in actual program and concatenate with campaign name,e.g keyvalue(campname+letter);
	}
}

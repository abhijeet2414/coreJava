package oops;

import java.text.SimpleDateFormat;
import java.util.Date;

public class EncapsuleTest extends Encapsule{

	public static void main(String[] args) {
		
		EncapsuleTest enTest=new EncapsuleTest();
		enTest.setname("Abhijeet");
		enTest.setPassword("Patil");
		String result=enTest.getName();
		String result1=enTest.getPassword();
		System.out.println(result);
		System.out.println(result1);
		
		Date date=new Date();
		SimpleDateFormat sim=new SimpleDateFormat("dd-MM-yyyy hh:mm:ss");
		System.out.println(sim.format(date));

	}

}

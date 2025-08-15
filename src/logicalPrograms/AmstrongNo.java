package logicalPrograms;

public class AmstrongNo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	  int org=9785859;
	  int sum=0;
	  
	  for(int i=org;i>0;i=i/10)
	  {
		  int rem=i%10;
		  sum=sum+(rem*rem*rem);
	  }
	  
	  if(org==sum)
	  {
		  System.out.println(org+ " is Amstrong number ");
	  }
	  else {
		System.out.println(org+ " is not Amstrong number ");
	}

	}

}

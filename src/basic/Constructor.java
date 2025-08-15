package basic;

public class Constructor {
	
	  int a;
	 String name;
	
	Constructor(int a, String name)
	{
		this.a=a;
		this.name=name;
	}
	 public void display()
	 {
		 System.out.println(a +" "+ name);
	 }

	public static void main(String[] args) {
		Constructor c=new Constructor(24, "Abhijeet"); 
//		This is how a constructor initializes the variables
		c.display();
//		Constructor constructor=new Constructor();
//		constructor.a=56;
//		int c;
		
		
		
		

	}

}

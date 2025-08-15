
package basic;

public class Method {

	static int a = 90;
	int b = 60;

	public static void main(String[] args) {
		Method d=new Method();
		System.out.println(d.b);//non-static data members not able to call directly need to create object
		System.out.println(a);


	}

	public  void helo(){
		System.out.println(a); //in non-static method both static and non-static data members able to call directly
		System.out.println(b); // but in static method only able to call static data members directly
		}
}

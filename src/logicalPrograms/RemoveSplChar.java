package logicalPrograms;

public class RemoveSplChar {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String a="Ab$h*@ij#7eet^";
		String correct=a.replaceAll("[^a-zA-Z]", "");
		System.out.println(correct);

	}

}
 
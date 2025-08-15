package logicalPrograms;

public class CommonElementBtwArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String arr1[] = { "Java", "Python", "PHP", "C#", "C++","SQL" };
		String arr2[] = { "SQL", "MySql", "Oracle", "C#", "Java","PHP" };
		
		for(int i=0;i<=arr1.length-1;i++)
		{
			for(int j=0;j<=arr2.length-1;j++)
			{
				if(arr1[i]==arr2[j])
				{
					System.out.println(arr1[i]);
				}
			}
		}

	}

}

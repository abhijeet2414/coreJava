package array;

public class DuplicateArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[] = { 2, 4, 6, 8, 9, 2, 5,5 };
		
		for(int i=0;i<=arr.length-1;i++)
		{
			for(int j=i+1;j<=arr.length-1;j++)
			{
				if(arr[i]==arr[j])
				{
					System.out.println("Duplicate array element "+arr[j]);
				}
			}
		}

	}

}

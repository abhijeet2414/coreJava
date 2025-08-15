package logicalPrograms;

import java.util.ArrayList;
import java.util.Scanner;

public class FindGivenNofromGivenArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {24,5,59,26,75,15,26,86,59,15,24,5,26,75,15,86,26};
		System.out.println("Check searched no available in array and on which indices");
		Scanner scanner=new Scanner(System.in);
		int searchNo=scanner.nextInt();
		
		ArrayList a=new ArrayList<>();
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]==searchNo)
			{
				a.add(i);
			}
		}
		if(a.isEmpty())
		{
			System.out.println("Number not found");
		}
		else {
			System.out.print("given no is in indices: ");
			
			for(Object obj:a)
			{
				System.out.print(obj+",");
			}
		}

	}

}

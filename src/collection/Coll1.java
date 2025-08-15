package collection;

import java.util.ArrayList;
import java.util.Iterator;

public class Coll1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList arrayList=new ArrayList();
		arrayList.add(500);
		arrayList.add("abhijeet");
		
		Iterator ar=arrayList.iterator();
		while (ar.hasNext()) {
			System.out.println(ar.next());
			
			System.out.println(arrayList);

			
			
		}

	}

}

package logicalPrograms;

import java.net.MulticastSocket;

public class ArrayRevese {

	public static void main(String[] args) {
		String[] citie = { "pune", "mumbai", "satara", "sangali", "dhule" };
//		String []reverse =null;
//		String[]
		for (int i = 0; i <= citie.length - 1; i++) {
			String temp = citie[i];
			citie[i] = citie[citie.length - 1];
			citie[citie.length - 1] = temp;
//		citie
		}
		System.out.println();

	}

}

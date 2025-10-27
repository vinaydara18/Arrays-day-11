package com.codegnan.arrays;

public class Main1 {

	public static void main(String[] args) {
		int[][][] a= {{{10,20,30},{40,50}},{{60},{70,80},{90,100,110}}};
		//System.out.println(a[0][1][1]);
		//System.out.println(a[1][0][2]); 
		//System.out.println(a[1][2][1);
		//System.out.println(a[1][2][2]);
		//System.out.println(a[2][1][0]);
		//System.out.println(a[1][1][1]);
		for(int i=0;i<a.length;i++) {
			for(int j=0;j<a[i].length;j++) {
				for(int k=0;k<a[i][j].length;k++) {
					System.out.print(a[i][j][k]+" ");
				}
				System.out.println();
			}
			System.out.println("-----------------");
		}
	}

}



import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int [][]arr=new int[n][n];
		for(int i=0;i<n;i++){
		    for(int j=0;j<n;j++){
		        arr[i][j]=sc.nextInt();
		    }   
		}
			int [][]temp=new int [n][n];
		for(int col=0;col<n;col++){
		    for(int row=n-1;row>=0;row--){
		       temp[col][n-1-row]=arr[row][col];
		        System.out.print(temp[col][n-1-row]);
		    }   
		    System.out.println();
		}
		  
	
	}
}

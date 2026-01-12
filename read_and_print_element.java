package array;

import java.util.Scanner;

public class read_and_print_element {

    public static void main(String[] args) {
    	System.out.println("Enter number of :");
    	Scanner po = new Scanner (System.in);
    	
    	int n =po.nextInt();
    	int []arr = new int[n];
    	
    	System.out.println("enter array element");
    	
    	for(int i=0;i<n;i++) {
    		
    		arr[i]=po.nextInt();
    	}
    	System.out.println("Array element");
    	for(int i=0;i<n;i++) {
    		System.out.println(arr[i]+ " ");
    	}   	
      } 
    }



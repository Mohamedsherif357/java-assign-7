package array;

    	public class find_the_smallest_element {
    	    public static void main(String[] args) {

    	        int[] arr = {89, 7, 4, 5, 15};

    	        int smallest = arr[0];

    	        for (int i = 1; i < arr.length; i++) {
    	        	
    	            if (arr[i] < smallest) {
    	                smallest = arr[i];
    	            }
    	        }

    	        System.out.println("Smallest value is: " + smallest);
    	    }
    	

    }



public class LargestNumberarray {
	  /*The largest number is the maximum value present in a 
	   given set or array of numbers.*/
	
	  public static void main(String[]args) {
		  
		  LargestNumberarray  ls=  new LargestNumberarray();
		  ls.largestNumber();
		  ls.SecondlargestNumber();
}
	  
	  public void largestNumber() {
		  
		  int []arr= {10,45,2,99,23};
		  int largest=arr[0];
		  for(int i=1;i<arr.length;i++) {
			  
			  if(arr[i]>largest) {
				  
				  largest=arr[i];
			  }
		  }
		  System.out.println("largest Number :"+largest);
	  }

	  
	  
	  // Find  The  SecondLargestNumber 
	  public void SecondlargestNumber() {
		   int[] arr = {10, 45, 2, 99, 23};
           int largest = arr[0];
		   int secondLargest = arr[0];
		   
		   for (int i = 1; i < arr.length; i++) {

		       if (arr[i] > largest) {
		           secondLargest = largest;
		           largest = arr[i];
		       } else if (arr[i] > secondLargest && arr[i] != largest) {
		           secondLargest = arr[i];
		       }
		   }

		   System.out.println("Second largest number: " + secondLargest);

	   }
	  }
	  

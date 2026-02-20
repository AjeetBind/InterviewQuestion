public class SortArray {  
	public static void main(String[] args) {   
		int arr[] = {30, 10, 50, 20};   // Declare and initialize integer array
		
		// Outer loop: controls number of passes (Bubble Sort logic)
		for(int i = 0; i < arr.length - 1; i++) {
			
			// Inner loop: compares adjacent elements
			for(int j = 0; j < arr.length - 1; j++) {
				
				// If left element is greater than or equal to right element
				if(arr[j] >= arr[j + 1]) {
					
					int temp = arr[j];      // Store current element in temp
					
					arr[j] = arr[j + 1];    // Move smaller element to left
					
					arr[j + 1] = temp;      // Put temp value to right (swap complete)
				}
			}
		}
		// Print the sorted array
		for(int num : arr) {
			System.out.println(num);   // Print each element
		}
	}
}

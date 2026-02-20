
public class UncheckedException {
	
	 public void ArithmeticException() {
		 
		 try {
			    int a = 10 / 0;
			    System.out.println(a);
			} catch (ArithmeticException e) {
			    System.out.println("Cannot divide by zero");
			}
	 }
	
	 public void NullPointerExption() {
		   try {
			   
			  String  name =null;
			  System.out.println(name);
		   }catch(Exception nullpointerException){
			   System.out.println("Object is null");
		   } 
		   }
	public  void IndexOfBounException() {
		
		try {
			  
			 int[] arr = {10, 20, 30};
				System.out.println(arr[5]);
				
		  }catch(Exception ArrayIndexOutOfBoundsException) {
			
			   System.out.println("index value does not exit");
			  
		  }

	}
	 
  public static void main(String[] args) {
	  
	UncheckedException   ex=     new UncheckedException();
    ex.NullPointerExption();
    ex.IndexOfBounException();
    
    
}   
}

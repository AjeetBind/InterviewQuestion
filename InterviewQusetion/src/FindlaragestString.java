
public class FindlaragestString {
	
	 public static void main(String[] args) {
		 
		String str="This is java Program";
		String[]words=str.split(" ");
		String largestWord=words[0];
		for(int i=1;i<words.length;i++) {
			
			if(words[i].length()>largestWord.length()) {
				
				largestWord=words[i];
			}
		}
		System.out.println("Largest word is : "+largestWord);
		
	}

}

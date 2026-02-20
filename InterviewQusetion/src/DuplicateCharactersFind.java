public class DuplicateCharactersFind {

	public static void main(String[] args) {
		String str = "Ajeet"; 
		char ch[] = str.toCharArray();

		for (int i = 0; i < ch.length; i++) {
			int count = 1;

			for (int j = i + 1; j < ch.length; j++) {
				if (ch[i] == ch[j]) {
					count++;
					ch[j] = '0';
				}
			}
			// Yaha '0' use karna hai, 0 nahi
			if (count > 1 && ch[i] != '0') {
				System.out.println("Duplicate : " + ch[i] + " -> " + count);
			}
		}
	}
}

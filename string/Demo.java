package string;

public class Demo {

	public static void main(String args[]) {

		String name = "krushna";

		String sirname = "Raut";

		 for (int i = 0; i < name.length(); i++) {
			 System.out.println(name.charAt(i));
		 }

		 System.out.println(name.length());
		 
		 System.out.println(name.toUpperCase());
		 
		 System.out.println(name.toLowerCase());
		 
		 System.out.println(name == sirname);
		 
		 String fullname = name.concat(sirname);
		 
		 System.out.println(fullname);
		 
		 System.out.println(name.contains("java"));
		 
		 System.out.println(name.charAt(0));
		 
		 System.out.println(name.charAt(name.length()-1));

		StringBuilder sb = new StringBuilder("Hello");

		sb.append("Programming");
		sb.insert(5, "java");

		System.out.println(sb);

		// StringBuffer reverse = sb.reverse();

		// System.out.println(reverse);

		sb.replace(6, 9, "python");

		System.out.println(sb);

		sb.delete(2, 5);

		System.out.println(sb);

		String str = "krsuhna";

		StringBuilder sb1 = new StringBuilder(str);

		sb1.reverse();

		if (str.equals(sb1.toString())) {
			System.out.println("this is palindrome");
		} else {
			System.out.println("this string is not palindrome");
		}

		StringBuffer ex = new StringBuffer();

		ex.append("krushna");

		System.out.println(ex);

		StringBuffer thought = new StringBuffer("I love ");

		thought.append("Programming");

		System.out.println(thought);

		thought.reverse();

		System.out.println(thought);

		thought.delete(thought.length() - 3, thought.length());

		System.out.println(thought);

		StringBuffer sb2 = new StringBuffer("I love India");

		sb.replace(7, 12, "Bharat");

		System.out.println(sb2);

		System.out.println(sb.length());
		System.out.println(sb.capacity());
		
		String str2 = sb2.toString();
		
		System.out.println(str2);

	}
}
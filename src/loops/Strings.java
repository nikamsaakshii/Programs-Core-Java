package loops;

public class Strings {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str1="Sakshi";
		String str2=new String("C Language");
		String str3 = "Sakshi";
		
		
		System.out.println("str1");
		System.out.println("str2");
		
		//concatination using + operator
		String result = str1 +" " + str2;
		System.out.println(result);
		
		//length 
		int len = str1.length();
		System.out.println("Length of string: "+len);
		
		//any one character
		System.out.println("one character visible: "+str1.charAt(0));
		
		//substring
		System.out.println("sub string :"+str2.substring(5));
		
		System.out.println("substring :"+str1.substring(2,5));
		
		//uppercase
		System.out.println("uppercase : "+str1.toUpperCase());
		
		//lowercase
		System.out.println("lowercase: "+str2.toLowerCase());
		
		//check contain in string
		System.out.println("contain: "+str1.contains("pro"));
		System.out.println("contain: "+str2.contains("pro"));
		
		//check indexing value
		System.out.println("indexing :"+str1.indexOf('a'));
		
		//replace the string
		System.out.println("Replace: "+str2.replace('C', 'a'));
		
		//check equality
		System.out.println("Equality: "+str2.equals(str1));
		
		System.out.println("Equality : "+str1.equalsIgnoreCase(str3));
		
		//trim
		System.out.println("str3");
		System.out.println("trime :"+str3.trim());
		
		//Builder
		System.out.println();
		
		
	}

}

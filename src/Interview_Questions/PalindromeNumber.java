package Interview_Questions;

public class PalindromeNumber {

	public static void main(String[] args) 
	{
     String s="MDM";
     String rev="";
     String pal="";
     
     for(int i=s.length()-1;i>=0;i--)
     {
    	 char ch=s.charAt(i);
    	 rev=rev+ch;
     }
     System.out.println(rev);
     
     if(s.equals(rev))
     {
    	 System.out.println("String "+s+" is palindrome"+"="+rev);
     }
     else
     {
    	 System.out.println("String "+s+" is not palindrome"+"!"
    	 		+ "="+rev);
     }
	}

}

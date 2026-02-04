package Interview_Questions;

public class VowelsInString {

	public static void main(String[] args) 
	{
      String s="Testing";
      int count=0;
       for(int i=0;i<=s.length()-1;i++)
       {
    	   char ch=s.charAt(i);
    	   if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u')
    	   {
    		   //System.out.println(ch+ " is vowel");
    		   count++;
    	   }
    	   
       }System.out.println("Vowel count is "+ count);
	}

}

package Interview_Questions;

public class FindDuplicate {

	public static void main(String[] args)
	{
     String s="QapitolQa";
     String s1=s.toLowerCase();
     
     for(int i=0;i<s.length()-1;i++)
     {
    	 for(int j=i+1;j<s.length();j++)
    	 {
    		 if(s1.charAt(i)==s1.charAt(j))
    		 {
    			 System.out.println(s1.charAt(i));
    		 }
    	 }
     }
	}

}

package Interview_Questions;

public class StringReverse 
{
	public static void main(String[] args)
	{	        
	        String s="Test";
	        String rev = "";
	        
	        for(int i=s.length()-1;i>=0;i--)
	        {
		        rev=rev+s.charAt(i);
                
	        }
	        System.out.println(rev);
	    }
	}


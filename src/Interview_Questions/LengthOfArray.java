package Interview_Questions;

public class LengthOfArray {

	public static void main(String[] args)
	{
		int[] ar= {1,4,2,0};
	       for(int i=0;i<=ar.length;i++)
	       {
	           for(int j=i+1;j<ar.length;j++)
	           {
	               if(ar[i]<ar[j])
	               {
	                   int temp=ar[i];
	                   ar[i]=ar[j];
	                   ar[j]=temp;
	               }
	           }
	       }
	       for(int num:ar)
	       {
	    	   System.out.println(num);
	       }
	}

}

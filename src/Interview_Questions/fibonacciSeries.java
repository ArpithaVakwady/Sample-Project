package Interview_Questions;

public class fibonacciSeries {

	public static void main(String[] args) 
	{
      int a=0,b=1,fib;
	  System.out.println(a);
	  System.out.println(b);
      for(int i=0;i<=5;i++)
      {
    	  fib=a+b;
    	  System.out.print(", " + fib);
    	  a=b;
    	  b=fib;
      }
	}

}

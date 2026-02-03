package Jenkins_Practice;

public class Main_method 
{
	public static void main(String[] args)
	{
		Method1 m1=new Method1();
		m1.test();
		Method1 m2=new Method1();
		m2.test2("Twenty");
	
		
		privateModifier pm=new privateModifier();
		pm.setName("Arpitha");
		System.out.println(pm.getName());
		}
	

}

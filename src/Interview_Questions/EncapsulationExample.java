package Interview_Questions;

public class EncapsulationExample 
{
String Name;

private String get()
{
	return Name;
}

public void set(String NewName)
{
	this.Name=NewName;
}


public static void main(String[] args)
{
	EncapsulationExample EE=new EncapsulationExample();
	EE.Name="Arpitha";
	System.out.println(EE.Name);
}
}

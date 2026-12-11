class ftoc
{
public static void main(String args[])
{
 
float f,c,r;
f=Float.parseFloat(args[0]);
c=((f-32)*5)/9;
System.out.println("Celsius="+c);
System.out.println("Fahrenheit="+f);
}
}
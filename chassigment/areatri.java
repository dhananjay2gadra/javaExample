class areatri
{
public static void main(String args[])
{
double a,b,c,s,area;

a=Double.parseDouble(args[0]);
b=Double.parseDouble(args[1]);
c=Double.parseDouble(args[2]);

s=(a+b+c)/2;

area=s*(s-a)*(s-b)*(s-c);

area=Math.sqrt(area);

System.out.println("Area="+area);
}
}







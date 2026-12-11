class dsl
{
public static void main(String args[])
{

double x1,y1,x2,y2,d;

double c1,c2,c3,c4;



x1=Double.parseDouble(args[0]);
y1=Double.parseDouble(args[1]);

x2=Double.parseDouble(args[2]);
y2=Double.parseDouble(args[3]);


c1=(x2-x1);
c2=(y2-y1);

c3=Math.pow(c1,2);
c4=Math.pow(c2,2);

d=Math.sqrt(c1+c2);

System.out.println("Distance="+d);
}
}






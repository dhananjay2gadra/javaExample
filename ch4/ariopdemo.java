import java.util.Scanner;
class ariopdemo
{
public static void main (String args[])
{
Scanner sc=new Scanner(System.in);


int a,b,add,sub,mul,div,rem;

System.out.println("Enter The Value of a:");
a=sc.nextInt();
System.out.println("Enter The Value of b:");
b=sc.nextInt();
add=a+b;
sub=a-b;
mul=a*b;
div=a/b;
rem=a%b;
System.out.println("Value of a="+a);
System.out.println("Value of b="+b);
System.out.println("Value of add="+add);
System.out.println("Value of sub="+sub);
System.out.println("Value of mul="+mul);
System.out.println("Value of div="+div);
System.out.println("Value of Rem="+rem);
}
}




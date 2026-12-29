import java.util.Scanner;
class incpostpreex
{
public static void main(String args[])
{
Scanner sc=new Scanner(System.in);
int no1,no2,r1,r2;

System.out.println("Enter the no:");
no1=sc.nextInt();

System.out.println("Enter the no:");
no2=sc.nextInt();

r1=no1++;
r2=++no2;

System.out.println("No1:"+no1);
System.out.println("No2:"+no2);
System.out.println("R1:"+r1);
System.out.println("R2:"+r2);

}
}
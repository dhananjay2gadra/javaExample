import java.util.Scanner;
class asariopdemo
{
public static void main(String args[])
{
Scanner sc=new Scanner(System.in);

int no1,no2;

System.out.println("Enter The no:");
no1=sc.nextInt();

System.out.println("Enter The no:");
no2=sc.nextInt();
//no1=no1+no2;
no1 +=no2;

System.out.println("No1+No2:"+no1);




}
}
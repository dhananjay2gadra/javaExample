import java.util.Scanner;
class incinno
{
public static void main(String args[])
{
Scanner sc=new Scanner(System.in);
int no=45;

int inno;

System.out.print("Enter the no which you want to add into no:");
inno=sc.nextInt();

no +=inno; // no=no+inno;

System.out.println("Result :"+no);
}
}
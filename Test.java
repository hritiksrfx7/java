import java.util.*;
 class Test{
public static void main(String[] args){
Scanner sc = new Scanner(System.in);
System.out.println("Enter radius of circle" );
int r = sc.nextInt();
double res = 3.14* r*r;
System.out.println("Area of circle" + res);
 sc.close();
}

}
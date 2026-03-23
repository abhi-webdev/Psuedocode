import java.util.Scanner;

public class Sum_of_digit {
//    Declare num,a,d :integer
//    set count=0;
//    read num
//    set d=0
//     while(num>0)
//    a:= num mod 10
//      d=a+d then
//    num=num/10;
//    end while
//    print d
public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int num=sc.nextInt();
    int d=0,a=0;
    while(num>0){
        a=num%10;
        d+=a;
        num/=10;
    }
    System.out.println("sum "+ d);


}
}

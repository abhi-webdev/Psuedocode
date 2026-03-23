import java.util.Scanner;
/* if(condition)then
       st1;
       else st2;
 */

public class Greatorno {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int x=sc.nextInt();
        if (x>=5){
            System.out.println("greater than and equal 5");
        }else{
            System.out.println("not greater than 5");
        }
    }
}

package Number;
import java.util.Scanner;

/**
 * ArmstrongNo [n= 153, no of digit is 3 => (1*3 + 5*3 + 3*3 = 153)]
 */
public class ArmstrongNo {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a no: ");
        int n = sc.nextInt();

        int digit=0, temp=n,sum=0;

        while(temp>0){
            temp/=10;
            digit++;   
        }
        temp = n;
        while(temp>0){
            int r = temp%10, digitPow = 1;
            for(int i=1 ; i<=digit ; i++){
                digitPow *= r;
            }
            temp/=10;
            sum+=digitPow;
        }

        System.out.println(sum == n? n + " is a armstrong no" : n + " is not a armstrong no");
    }
}
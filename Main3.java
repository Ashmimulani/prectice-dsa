import java.util.Scanner;

public class Main3{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int x = 1;
        for(int i = 1;i<=n;i++){
            
            // for(int j = 1;j<=i;j++){
            //          System.out.print(j);
            // }
            
            // for(int space =1;space<=2*(n-i);space++){
            //     System.out.print(" ");
            // }
            for(int j = 1;j<=i;j++){
                     System.out.print(x);
                     x++;
            }
            System.out.println();
            
        }
        
    }
}
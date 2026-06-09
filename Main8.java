import java.util.Scanner;

public class Main8{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        char ch = 'Z';
        for(int i = 0;i<=n;i++){
            for(char j =1 ;j<=i;j++){
                System.out.print(j);
                ch--;
            }
            System.out.println();
        }
    }
}
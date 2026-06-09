import java.util.Scanner;

public class Main6{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for(int i = 0;i<=n;i++){
            for(int space =1;space<=(n-i);space++){
                System.out.print(" ");
            }
            for(char j = 'A';j<='A'+i;j++){
                System.out.print(j);
            }
             for(char j = 'A';j<='A'+i-1;j++){
                System.out.print(j);
            }
            System.out.println();
        }
    }
}
import java.util.Scanner;

public class Main7{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        char ch = 'A';
        for(int i = 0;i<=n;i++){
            for(int space =1;space<=(n-i);space++){
                System.out.print(" ");
            }
            for(char j = 'A';j<='A'+i;j++){
                System.out.print(j);
            }
             for(char j = 1;j<=i;j++){
                System.out.print(ch);
                ch++;
            }
            System.out.println();
        }
    }
}
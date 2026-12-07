import java.util.Scanner;
public class StaticWallet{
    static void deposit(int balance, int amount1){
        int deposited=balance+amount1;
        System.out.println("Balance after depositing:"+deposited);
    }
    static void withdraw(int balance, int amount2){
        int withdrawn=balance-amount2;
        System.out.println("Balance after withdrawal:"+withdrawn);
    }

    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int balance_1=sc.nextInt();
        int balance_2=sc.nextInt();
        StaticWallet.withdraw(balance_1,1000);
        StaticWallet.withdraw(balance_2, 1000);
      StaticWallet.deposit(balance_1,2000);
        StaticWallet.deposit(balance_2, 2000);
    }
}
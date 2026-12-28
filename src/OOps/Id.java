package OOps;
import java.util.*;
import OOps.BankAccount;
public class Id {
    public static void main(String[] args) {
        Scanner cc =  new Scanner(System.in);
        BankAccount C = new BankAccount();

        //AC Name
        System.out.println("Enter Account Holder Name");
        String Name = cc.nextLine();
        C.setAccountHolderName(Name);

        //AC Number
        System.out.println("Enter Account Number 8 Digits");
        long ACNo = cc.nextLong();
        C.setAccountNo(ACNo);

        //AC Pin
        System.out.println("Enter Account Pin 4 ");
        int ACPin = cc.nextInt();
        C.setPIN(ACPin);

//        AC Balance
//        System.out.println("Enter Your Amount:");
//        int ACBal = cc.nextInt();
//        C.setBalance(ACBal);

        System.out.println();
        System.out.println("Account Holder Name : " + C.getAccountHolderName());
        System.out.println("Your Account Number : " + C.getAccountNo());
        System.out.println("Account Balance " + C.getBalance());
    }
}

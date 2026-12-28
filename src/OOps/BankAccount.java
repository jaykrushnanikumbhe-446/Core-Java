package OOps;

import java.sql.SQLOutput;

public class BankAccount {
      private String AccountHolderName;
      private long AccountNo;
      private int PIN;
      private int Balance;

    public int getBalance() {
        return Balance;
    }

//    public void setBalance(int balance) {
//        Balance = balance;
//    }

    public void setPIN(int PIN) {
        if (PIN < 1000 || PIN > 9999) {
            System.out.println("Invalid Input !!");
        }
        this.PIN = PIN;
    }

    public long getAccountNo() {
        return AccountNo;
    }

    public void setAccountNo(long accountNo) {
        AccountNo = accountNo;
    }

    public String getAccountHolderName() {
        return AccountHolderName;
    }

    public void setAccountHolderName(String accountHolderName) {
        AccountHolderName = accountHolderName;
    }
}


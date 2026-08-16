package org.example.QuestionsPractice;
import java.util.Scanner;
public class BankAccount {
    private int balance = 0;
    private String AccountNumber = " ";
    private String HolderName = " ";

    Scanner s = new Scanner(System.in);

    public void CreateBankAccount(){
        System.out.print("Enter Your First Name:");
        HolderName = s.next();
        System.out.print("Enter your Birthdate:");
        int BDate = s.nextInt();
        System.out.println("Your Account is created successfully!");
        AccountNumber = HolderName+BDate+"@SBI";
        System.out.println("Your Bank Account number is: "+AccountNumber );
    }
    public void credit(){
        System.out.println("Enter your Account Number:");
        String AccN = s.next();
        if(AccN.equals(AccountNumber)){
            System.out.println("Enter Amount:");
            int Amount = s.nextInt();
            balance+=Amount;
            System.out.println("Amount credited successfully!");
        }else{
            System.out.println("Invalid Account Number!");
        }
    }
    public void Withdraw() {
        System.out.println("Enter your Account Number:");
        String AccN = s.next();
        if (AccN.equals(AccountNumber)) {
            System.out.println("Enter Amount:");
            int Amount = s.nextInt();
            if (Amount <= balance) {
                balance -= Amount;
                System.out.println("Withdrawal successful!");
            } else {
                System.out.println("Insufficient Amount if Money.");
            }
        } else {
            System.out.println("Invalid Account Number!");
        }
    }
    public void ShowBalance(String AccN){
        if(AccN.equals(AccountNumber)){
            System.out.println("Balance: "+balance);
        }else{
            System.out.println("Invalid Account NUmber!");
        }
    }
}

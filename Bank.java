package BankApplication;

import java.util.ArrayList;
import java.util.Scanner;

public class Bank{
    ArrayList<Account> accountHolderList = new ArrayList<Account>();
    Scanner sc = new Scanner(System.in);

    public void features()
    {
        //infinite Loop
        for (; ;) {
            
            System.out.println("***  WELCOME TO SBI   ***");
            System.out.println("\n FEATURES");
            System.out.println("1.ADD ACCOUNT");
            System.out.println("2.VIEW ALL ACCOUNTS");
            System.out.println("3.REMOVE ACCOUNT");
            System.out.println("4.EXIT");

            System.out.println("Enter your Option: ");
            int op = sc.nextInt();

            switch(op){
                 case 1-> addAccount();
                 case 2-> viewAccountList();
                 case 3-> removeAccount();
                 case 4-> System.exit(0);
                 default -> System.out.println("INVALID OPTION");
            }
        }
    }
    //
    public void addAccount(){
        System.out.println("\n NEW ACCOUNT CREATION");
        System.out.println("Enter your Name: ");
        String accountHolderName = new Scanner(System.in).nextLine();

        System.out.println("Enter your Address: ");
        String address = new Scanner(System.in).nextLine();

        System.out.println("Enter your Contact: ");
        long contact = new Scanner(System.in).nextLong();

        Account account = new Account(accountHolderName, address, contact);
        accountHolderList.add(account);
    }
    public void viewAccountList(){

        if(accountHolderList.size()==0)
        {
             System.out.println("\n NO ACCOUT HOLDER FOUND \n");
             return;
        }

        System.out.println("***   ALL ACCOUNT HOLDER LIST   ***");
        for(Account object : accountHolderList){
            object.displayAccountDetails();
            System.out.println("------------------------------------");
        }
    }
    public void removeAccount(){
        if(accountHolderList.size()==0){
            System.out.println("\n NO ACCOUNT DATA FOUND \n");
            return;
        }
        System.out.println("Enter your ACCOUNT_NUMBER: ");
        final long  USER_ACCOUNT_NUMBER = sc.nextLong();


        for(int i =0; i<=accountHolderList.size()-1; i++)
        {
            Account object = accountHolderList.get(i);
            if(object.ACCOUNT_NUMBER == USER_ACCOUNT_NUMBER)
            {
                accountHolderList.remove(i);
                System.out.println("\n ACCOUNT REMOVED SUCCESSFULLY");
                return;
            }
        }
        System.out.println("\n ACCOUNT NOT FOUND \n");
    }
    

    
}
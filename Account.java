package BankApplication;

 public class Account{
    static long accountNumber1=123456789;
    String accountHolderName ;
    String address ;
    long contact ;
    final static String BANK_NAME="STATE BANK OF INDIA" ;
    final static String IFSC_CODE="SBIN0000001" ;

    final long ACCOUNT_NUMBER = accountNumber1++;


     Account(String accountHolderName, String address, long contact){
           this.accountHolderName = accountHolderName;
           this.address =address;
           this.contact = contact; 
        }

    public void displayAccountDetails(){
        System.out.println("\n Account Details ");
        System.out.println("Account Holder Name: "+ accountHolderName);
        System.out.println("Address: "+address);
        System.out.println("Contact: "+contact);
        System.out.println("Bank: "+BANK_NAME);
        System.out.println("Ifsc Code: "+IFSC_CODE);
        System.out.println("Account Number: "+ACCOUNT_NUMBER);
    }
}
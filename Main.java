class Bank {
String bankName;
int userld;
String userName;
long accountNumber;
String accountType;
double balance;

Bank(String bankName,int userld,String userName,long accountNumber,String accountType,double balance){
    this.bankName=bankName;
    this.userld =userld;
    this.userName =userName;
    this.accountNumber =accountNumber;
    this.accountType=accountType;
    this.balance=balance;
}
void displayBankDetails(){
    System.out.println(bankName);
}
void displayUserDetails(){
     System.out.println("User ID: "+userld);
     System.out.println("User Name: "+userName);
}
// Some changes
void displayAccountDetails(){
     System.out.println("Account Number: "+accountNumber);
      System.out.println("Account Type: "+accountType);
       System.out.println("Current Balance: "+balance);
}
String accountSummary(){
String res ="";
return res;
}

}

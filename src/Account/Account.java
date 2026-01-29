/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Account;

public class Account {
     private String AccountNumber;
     private double currentBalance;
     
     public Account(String AccountNumber){
         if(IsValid(AccountNumber)){
             this.AccountNumber=AccountNumber;
         }
         this.currentBalance=0;
     }
      public Account(String AccountNumber,double balance){
         if(IsValid(AccountNumber) & IsBalanceValid(balance)){
             this.AccountNumber=AccountNumber;
             this.currentBalance=balance;
         }
         
     }

    private boolean IsValid(String AccountNumber) {
        
        if(AccountNumber.length() <5){
            return false;
        }
        if(!AccountNumber.substring(0, 1).matches( "^[a-zA-Z].*" )){
            return false;
        }
        if(!AccountNumber.substring(2, 3).matches( "[-+]?\\d+"  )){
            return false;
        }if(AccountNumber.substring(4).length() <5){
            return false;
        }
        return true;
        }

    public void addBalance(double balance){
        this.currentBalance=this.currentBalance+balance;
    }
    public void spendBalance(double balance){
        this.currentBalance=this.currentBalance-balance;
    }
    private boolean IsBalanceValid(double balance) {
        return balance >= 0;
        }

    /**
     * @return the AccountNumber
     */
    public String getAccountNumber() {
        return AccountNumber;
    }

    /**
     * @return the currentBalance
     */
    public double getCurrentBalance() {
        return currentBalance;
    }
}

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Functionalities;

import Account.*;
import Transaction.Transaction;
import Transaction.TransactionType;


public class AddTransaction {
    
    public Transaction addWithdrawTransaction(Account n,double Amount){
        if(n instanceof DebitAccount){
            double total=n.getCurrentBalance()-Amount;
            if(total>0){
                n.spendBalance(Amount);
                return new Transaction(n.getAccountNumber(),TransactionType.withdrawal,Amount);
            }
        }
         if(n instanceof CreditAccount){
             return new Transaction(n.getAccountNumber(),TransactionType.withdrawal,Amount);
         }
         return null;
        
    }
       public Transaction addTransferTransaction(Account n,double Amount){
        if(n instanceof DebitAccount || n instanceof SavingAccount){
            double total=n.getCurrentBalance()-Amount;
            if(total>0){
                 n.spendBalance(Amount);
                return new Transaction(n.getAccountNumber(),TransactionType.transfer,Amount);
            }
        }
         if(n instanceof CreditAccount){
              n.spendBalance(Amount);
             return new Transaction(n.getAccountNumber(),TransactionType.transfer,Amount);
         }
         return null;
        
    }
         public Transaction addCardTransaction(Account n,double Amount){
        if(n instanceof DebitAccount ){
            double total=n.getCurrentBalance()-Amount;
            if(total>0){
                 n.spendBalance(Amount);
                return new Transaction(n.getAccountNumber(),TransactionType.card,Amount);
            }
        }
         if(n instanceof CreditAccount){
              n.spendBalance(Amount);
             return new Transaction(n.getAccountNumber(),TransactionType.card,Amount);
         }
         return null;
        
    }
         public Transaction addDepositTransaction(Account n,double Amount){
                n.addBalance(Amount);
                return new Transaction(n.getAccountNumber(),TransactionType.deposit,Amount);
        
        
    }
}

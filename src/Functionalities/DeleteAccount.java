/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Functionalities;

import Account.Account;
import Customer.Customer;
import Transaction.*;
import java.util.ArrayList;
import java.util.List;


public class DeleteAccount {
    
    public Transaction WithDrawMoney(Customer c,Account n){
        
        Transaction t=new Transaction(n.getAccountNumber(),TransactionType.withdrawal,n.getCurrentBalance());
        
        for (int i=0;i<c.getAccounts().size();i++){
            
            if(c.getAccounts().get(i).getAccountNumber().equals(n.getAccountNumber())){
                c.getAccounts().remove(i);
                break;
            }
        }
        return t;
    }
     public Transaction TransferMoney(Customer c,Account n,Account n1){
         
          Transaction t=new Transaction(n.getAccountNumber(),TransactionType.transfer,n.getCurrentBalance());
          n1.addBalance(n.getCurrentBalance());
          
       for (int i=0;i<c.getAccounts().size();i++){
            
            if(c.getAccounts().get(i).getAccountNumber().equals(n.getAccountNumber())){
                c.getAccounts().remove(i);
            }
            if(c.getAccounts().get(i).getAccountNumber().equals(n.getAccountNumber())){
                c.getAccounts().remove(i);
                c.getAccounts().set(i, n1);
            }
        } 
       return t;
    }
    public List<Transaction> DeleteAll(Customer c){
        List<Transaction> list=new ArrayList<>();
        
        c.getAccounts().forEach((account) -> {
            list.add(new Transaction(null,TransactionType.withdrawal,account.getCurrentBalance()) );
            
        });
        c.getAccounts().clear();
        return list;
        
    }
}

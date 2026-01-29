
package Functionalities;

import Account.*;
import Customer.Customer;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

public class OpenAccount {
    
    public void openBankAccount(Customer c,Account n){
        
        if(ValidAccountNumber(c)){
            
            if(!ValidAge(c) & n instanceof DebitAccount ){
                c.getAccounts().add(n);
                return;
            }
            if(n instanceof SavingAccount & ValidAccountType(c) & ValidAge(c)){
               c.getAccounts().add(n);
               return;
            }
            if(n instanceof CreditAccount & ValidAge(c)){
                c.getAccounts().add(n);
            }
        }
        
    }
    public Boolean ValidAccountNumber(Customer c){
        return c.getAccounts().size()<5;
    }
    
    public Boolean ValidAge(Customer c){
        long age = LocalDate.from(c.getDOB()).until(LocalDate.now(), ChronoUnit.YEARS);
        
        return age>=18;
    }
    
    public Boolean ValidAccountType(Customer c){
        
        
        List<Account > accounts=c.getAccounts();
        
        Boolean SavingAccountFlag=false;
        Boolean CreditAccountFlag=false;
        
        for (Account acc : accounts){
            
             if(acc instanceof SavingAccount){
                SavingAccountFlag=true;
            }
            if(acc instanceof CreditAccount){
                CreditAccountFlag=true;
            }
        }
        if(!CreditAccountFlag){
            return true;
        }else if(!SavingAccountFlag){
            return true;
        }
        return false;
    }
}

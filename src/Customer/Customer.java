/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Customer;

import Account.Account;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;


public class Customer {
    private String id;
    private String name;
    private LocalDate DOB;
     private List<Account> accounts;

     public Customer(String id,String name,LocalDate dob){
         this.id=id;
         this.name=name;
         this.DOB=dob;
         accounts=new ArrayList<>();
     }
    /**
     * @return the id
     */
    public String getId() {
        return id;
    }

    /**
     * @return the name
     */
    public String getName() {
        return name;
    }

    /**
     * @return the DOB
     */
    public LocalDate getDOB() {
        return DOB;
    }

    /**
     * @return the accounts
     */
    public List<Account> getAccounts() {
        return accounts;
    }
      
    
}

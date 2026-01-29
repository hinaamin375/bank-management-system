/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Account;


public class DebitAccount extends Account{
    private String cardAttribute;
     
    public DebitAccount(String AccountNumber,double balance,String cardAttribute ) {
        super(AccountNumber,balance);
        
         if((cardAttribute+"").length()==16){
            this.cardAttribute=cardAttribute;
        }
    }
    
}

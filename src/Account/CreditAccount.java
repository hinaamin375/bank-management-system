
package Account;


public class CreditAccount extends Account{
    private String cardAttribute;
    
    public CreditAccount(String AccountNumber ,double balance,String cardAttribute) {
        super(AccountNumber,balance);
        
        if((cardAttribute+"").length()==16){
            this.cardAttribute=cardAttribute;
        }
    }
    
}


package Account;

public class SavingAccount extends Account{
    private int interest;
    
    public SavingAccount(String AccountNumber,Double balance,int interest) {
        super(AccountNumber,balance);
        this.interest=interest;
    }
    public SavingAccount(String AccountNumber,Double balance) {
        super(AccountNumber,balance);
    }
    
}

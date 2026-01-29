
package Transaction;


public class Transaction {


    private String reference;
    private TransactionType type;
    private double amount;
    
     
    public Transaction(String reference,TransactionType type,double amount){
        this.reference=reference;
        this.type=type;
        this.amount=amount;
        
        if(type.equals(TransactionType.withdrawal) & amount >0){
            this.amount=-amount;
        }
        if(type.equals(TransactionType.deposit) & amount <0){
            this.amount=-amount;
        }
        
    }

        /**
     * @return the reference
     */
    public String getReference() {
        return reference;
    }

    /**
     * @return the type
     */
    public TransactionType getType() {
        return type;
    }

    public double getAmount() {
        return amount;
    }
  
    
}

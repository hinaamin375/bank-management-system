package Database;


import Account.DebitAccount;
import Customer.Customer;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;


public class DebitAccountDB {

	public static final String DB_FILENAME = "debit_accounts.csv";
	public static final String SEPARATOR = ",";
	
	/** Database Function **/
	/** Read and Write from database**/
	public static void loadDebitAccount(ArrayList<Customer> al) throws IOException {
		ArrayList<String> stringArray = DatabaseIO.read(DB_FILENAME);

        for (int i = 0 ; i < stringArray.size() ; i++) {
		String st = (String)stringArray.get(i);
		StringTokenizer star = new StringTokenizer(st , SEPARATOR);
                
		String  CustomerID = star.nextToken();
		String  accountNumber= star.nextToken();
		String  Currentbalance= star.nextToken();
                String  cardAttribute= star.nextToken();
                
                Customer c=CustomerDB.checkCustomer(CustomerID,al);
                
                if(c!=null){
                   
                   c.getAccounts().add(new DebitAccount(accountNumber,Double.parseDouble(Currentbalance),cardAttribute));
                }
                
		
			}
			
	}
	

}

package Database;


import Account.SavingAccount;
import Customer.Customer;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;


public class SavingAccountDB {

	public static final String DB_FILENAME = "savings_accounts.csv";
	public static final String SEPARATOR = ",";
	
	/** Database Function **/
	/** Read and Write from database**/
	public static void loadSavingAccount(ArrayList<Customer> al) throws IOException {
		ArrayList<String> stringArray = DatabaseIO.read(DB_FILENAME);

        for (int i = 0 ; i < stringArray.size() ; i++) {
		String st = (String)stringArray.get(i);
		StringTokenizer star = new StringTokenizer(st , SEPARATOR);	
		String  CustomerID = star.nextToken().trim();
		String  accountNumber= star.nextToken().trim();	
		String  Currentbalance= star.nextToken().trim();
                
                Customer c=CustomerDB.checkCustomer(CustomerID,al);
                if(c!=null){
                    c.getAccounts().add(new SavingAccount(accountNumber,Double.parseDouble(Currentbalance)));
                }
		
			}
			
	}
	

}

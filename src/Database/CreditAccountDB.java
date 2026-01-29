package Database;


import Account.CreditAccount;
import Customer.Customer;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;


public class CreditAccountDB {

	public static final String DB_FILENAME = "credit_accounts.csv";
	public static final String SEPARATOR = ",";
	
	/** Database Function **/
	/** Read and Write from database**/
	public static void loadCreditAccount(ArrayList<Customer> al) throws IOException {
		ArrayList<String> stringArray = DatabaseIO.read(DB_FILENAME);

        for (int i = 0 ; i < stringArray.size() ; i++) {
		String st = (String)stringArray.get(i);
		StringTokenizer star = new StringTokenizer(st , SEPARATOR);	
		String  CustomerID = star.nextToken().trim();
		String  accountNumber= star.nextToken().trim();	
		String  Currentbalance= star.nextToken().trim();
                String  cardAttribute= star.nextToken().trim();
                Customer c=CustomerDB.checkCustomer(CustomerID,al);
                if(c!=null){
                    c.getAccounts().add(new CreditAccount(accountNumber,Double.parseDouble(Currentbalance),cardAttribute));
                }
		
			}
			
	}
	

}

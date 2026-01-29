package Database;

import Customer.Customer;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;


public class CustomerDB {

	public static final String DB_FILENAME = "customers.csv";
	public static final String SEPARATOR = ",";
	
	/** Database Function **/
	/** Read and Write from database**/
	public static ArrayList<Customer> readCustomer() throws IOException {
		ArrayList<String> stringArray = DatabaseIO.read(DB_FILENAME);
		ArrayList<Customer> alr = new ArrayList<Customer>() ;

        for (int i = 0 ; i < stringArray.size() ; i++) {
		String st = (String)stringArray.get(i);
		StringTokenizer star = new StringTokenizer(st , SEPARATOR);	
		String  name = star.nextToken().trim();
		String  ID = star.nextToken().trim();	
		String  DOB= star.nextToken().trim();
		
                Customer stud = new Customer(ID,name,LocalDate.parse(DOB));
				// add to list
				alr.add(stud) ;
			}
			return alr ;
	}
	
	public static Customer checkCustomer(String Number,ArrayList<Customer> al){

		for (int i = 0; i < al.size(); i++) {
			Customer f = (Customer) al.get(i);

			if (f.getId().equals(Number) )
				return f;
		}

		return null;
    }
}

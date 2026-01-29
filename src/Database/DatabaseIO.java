package Database;

import java.io.*;

import java.util.List;
import java.util.ArrayList;

public class DatabaseIO {
	/** Read the contents of the given file. */
	public static ArrayList<String> read(String filename) throws IOException {
            String line;
            ArrayList<String> data = new ArrayList<>();
            try   {  
            BufferedReader br = new BufferedReader(new FileReader(filename)); 
            while ((line = br.readLine()) != null)   //returns a Boolean value  
                {
                data.add(line);
                 }  
            br.close();
               }   
               catch (IOException e){
                  System.out.println("\n File not Found");
                  e.printStackTrace();
            }  
		
		return data;
	}

	/** Write the contents of the given file. */
	public static void write(String fileName, List<String> data) throws IOException {
	
            try {
           PrintWriter  pw = new PrintWriter(new File(fileName));
            StringBuilder builder = new StringBuilder();
            for (int i = 0; i < data.size(); i++) {
				builder.append((String) data.get(i));
                                builder.append('\n');
			}
            pw.write(builder.toString());
             pw.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
         
       
	}
	
	

}

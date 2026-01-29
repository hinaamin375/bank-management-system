package GUI;

import Customer.Customer;
import Database.*;
import java.io.IOException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.*;

public class GuiProject {
  static ArrayList<Customer> al;
  
    public static void main(String[] args) {
        initialize();
        JFrame frame = new JFrame("Drop Down MENU");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
       
        frame.setSize(600, 200);
         frame.setLocationRelativeTo(null);
        frame.add(new MenuSelect(getCustomer()));
        frame.setVisible(true);
    }
    public static void initialize(){
      try {
             al = CustomerDB.readCustomer();
             DebitAccountDB.loadDebitAccount(al);
             CreditAccountDB.loadCreditAccount(al);
             SavingAccountDB.loadSavingAccount(al);
        } catch (IOException ex) {
            Logger.getLogger(GuiProject.class.getName()).log(Level.SEVERE, null, ex);
        }
       
    }

    private static String[] getCustomer() {
        String[] s=new String[al.size()];
        
        for(int i=0;i<s.length;i++){
            s[i]=al.get(i).getId()+" | "+ al.get(i).getName();
        }
        return s;
        }
    
}

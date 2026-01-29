package GUI;

import Account.*;
import Customer.Customer;
import static GUI.GuiProject.al;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MenuSelect2 extends JPanel{
    static Customer c;
    //fields
    JTextArea topText = new JTextArea("You have choosen: ");
    JComboBox menu;
    JTextArea bottomText = new JTextArea("You chose: ");
    
    public MenuSelect2(Customer c) {
        this.setLayout(new BoxLayout(this,BoxLayout.Y_AXIS));
        this.c=c;
        this.add(topText);
        menu = new JComboBox(getOptions(c));
        this.add(menu);
        this.add(bottomText);
        menu.addActionListener(new MenuListener());
    }

    private String[] getOptions(Customer c) {
         String[] s=new String[c.getAccounts().size()];
        String type="";
        for(int i=0;i<s.length;i++){
            Account n=c.getAccounts().get(i);
            
            if(n instanceof CreditAccount){
                type="Credit";
            }else if(n instanceof DebitAccount){
                type="Debit";
            }else{
                type="Saving";
            }
            s[i]=type+" xxx-"+n.getAccountNumber().substring(n.getAccountNumber().length()-4, n.getAccountNumber().length());
        }
        return s;
         }

    private class MenuListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            JComboBox menu = (JComboBox) e.getSource();
            int index=menu.getSelectedIndex();
            
            bottomText.setText("You selected: "+menu.getSelectedItem().toString()+
                    "\nAccount Number: " + c.getAccounts().get(index).getAccountNumber()+
                    "\nBalance : "+c.getAccounts().get(index).getCurrentBalance());
            
            
        }
    }
    
}


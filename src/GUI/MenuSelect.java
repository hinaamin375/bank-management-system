package GUI;

import Customer.Customer;
import Database.CustomerDB;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MenuSelect extends JPanel{
    
    //fields
    JTextArea topText = new JTextArea("Welcome! Please choose an option "
                + "from the menu below.");
    JComboBox menu;
    private JButton button = new JButton("View account details!");
    JTextArea bottomText = new JTextArea("You chose: ");
    
    public MenuSelect(String[] options) {
        this.setLayout(new BoxLayout(this,BoxLayout.Y_AXIS));
        this.add(topText);
        menu = new JComboBox(options);
        this.add(menu);
        this.add(bottomText);
         button.addActionListener(new ButtonListener());
        this.add(button);
        menu.addActionListener(new MenuListener());
    }

    private class MenuListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            JComboBox menu = (JComboBox) e.getSource();
            String[] s=menu.getSelectedItem().toString().split(" ");
            Customer c=CustomerDB.checkCustomer(s[0].trim(), GuiProject.al);
            bottomText.setText("Customer id : " + s[0]+"\nCustomer name: "+c.getName()+"\nCustomer date of birth: "
            
            + c.getDOB()+"\nCustomer total bank accounts: "+ c.getAccounts().size());
          
        }
    }
     private class ButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            
         String[] s=menu.getSelectedItem().toString().split(" ");
         JFrame frame = new JFrame("Drop Down MENU 2");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
       
        frame.setSize(600, 200);
         frame.setLocationRelativeTo(null);
         Customer c=CustomerDB.checkCustomer(s[0].trim(), GuiProject.al);
        frame.add(new MenuSelect2(c));
        frame.setVisible(true);
          
        }
    }
     
    
    
}


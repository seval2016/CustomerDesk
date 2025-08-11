package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * @author seval
 */
public class LoginUI extends  JFrame{
    private JPanel container;
    private JPanel pnl_top;
    private JLabel lbl_title;
    private JPanel pnl_bottom;
    private JTextField fld_email;
    private JTextField fld_password;
    private JButton btn_login;
    private JLabel lbl_email;
    private JLabel lbl_password;

    public LoginUI() {
        this.add(container);
        this.setTitle("Müşteri Yönetim Sistemi");
        this.setSize(400,400);

        int x =(Toolkit.getDefaultToolkit().getScreenSize().width-this.getSize().width)/2;
        int y = (Toolkit.getDefaultToolkit().getScreenSize().height-this.getSize().height)/2;
        this.setLocation(x,y);
        this.setVisible(true);

        this.btn_login.addActionListener(e ->{
            if(this.fld_email.getText().equals("") && this.fld_password.getText().equals("")){

            }
        });
    }
}

package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.sql.ResultSet;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Login extends JFrame implements ActionListener {

    JLabel label1 ,label2,label3;
    JTextField textfield2;
    JPasswordField passwordfield3;
    JButton button1,button2,button3;

    Login(){
        super("BANK MANAGEMENT SYSTEM");
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/bank.png"));
        Image i2 = i1.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(350, 10, 100, 100);
        add(image);

        ImageIcon ii1=new ImageIcon(ClassLoader.getSystemResource("icon/card.png"));
        Image ii2=ii1.getImage().getScaledInstance(100,100,Image.SCALE_DEFAULT);
        ImageIcon ii3=new ImageIcon(ii2);
        JLabel iimage= new JLabel(ii3);
        iimage.setBounds(630,350,100,100);
        add(iimage);

        label1=new JLabel("WELCOME TO ATM");
        label1.setForeground(Color.white);
        label1.setFont(new Font("AvantGarde",Font.BOLD+Font.ITALIC,38));
        label1.setBounds(230,125,450,40);
        add(label1);

        label2 =new JLabel("CARD NO: ");
        label2.setForeground(Color.white);
        label2.setFont(new Font("Ralway",Font.BOLD,28));
        label2.setBounds(150,190,375,30);
        add(label2);

        textfield2=new JTextField(15);
        textfield2.setBounds(330,190,230,30);
        textfield2.setFont(new Font("Arial",Font.BOLD,14));
        add(textfield2);

        label3 =new JLabel("PIN NO: ");
        label3.setForeground(Color.white);
        label3.setFont(new Font("RalWay",Font.BOLD,28));
        label3.setBounds(150,250,375,30);
        add(label3);

        passwordfield3=new JPasswordField(13);
        passwordfield3.setBounds(330,250,230,30);
        passwordfield3.setFont(new Font("Arial",Font.BOLD,14));
        add(passwordfield3);

        button1=new JButton("Sign In");
        button1.setForeground(Color.white);
        button1.setBackground(Color.black);
        button1.setFont(new Font("Arial",Font.BOLD,14));
        button1.setBounds(330,300,100,35);
        button1.addActionListener(this);
        add(button1);


        button2=new JButton("Clear");
        button2.setBounds(470,300,100,35);
        button2.setFont(new Font("Arial",Font.BOLD,14));
        button2.setForeground(Color.white);
        button2.setBackground(Color.black);
        button2.addActionListener(this);
        add(button2);

        button3 =new JButton("Sign Up");
        button3.setBounds(330,350,240,35);
        button3.setFont(new Font("Arial",Font.BOLD,14));
        button3.setForeground(Color.white);
        button3.setBackground(Color.black);
        button3.addActionListener(this);
        add(button3);

        ImageIcon iii1=new ImageIcon(ClassLoader.getSystemResource("icon/backbg.png"));
        Image iii2=iii1.getImage().getScaledInstance(850,480,Image.SCALE_DEFAULT);
        ImageIcon iii3=new ImageIcon(iii2);
        JLabel iiimage=new JLabel(iii3);
        iiimage.setBounds(0,0,850,480);
        add(iiimage);


        setLayout(null);
        setLocation(400,200);
        setSize(850,480);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try{
            if(e.getSource()==button1){
                    Conn c = new Conn();
                    String cardno = textfield2.getText();
                    String pin = passwordfield3.getText();
                    String q = "select * from login where card_number = '"+cardno+"' and  pin = '"+pin+"'";
                    ResultSet resultSet = c.statement.executeQuery(q);
                    if (resultSet.next()){
                        setVisible(false);
                        new main_Class(pin);
                    }else {
                        JOptionPane.showMessageDialog(null,"Incorrect Card Number or PIN");
                    }

            }
            else if (e.getSource()==button2) {
                textfield2.setText("");
                passwordfield3.setText("");

            }
            else if(e.getSource()==button3){
                new SignUp();

            }
        }
        catch (Exception E){
            E.printStackTrace();
        }

    }

    public static void main(String[] args) {
        new Login();
    }
}

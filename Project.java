import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.*;
import java.io.*;

public class Project extends JFrame
{
    private JPanel panel;
    private JLabel label1, label2, label3, label4, label5, label6, label7, label8, label9, label10;
    private ImageIcon img;

    private JTextField tfName, tfPhone;
    private JComboBox cbArea, cbRestaurant;

    private JCheckBox cb1, cb2, cb3, cb4, cb5, cb6, cb7, cb8;

    private JPasswordField pf;
    private JRadioButton jb1, jb2, jb3;
    private ButtonGroup bg;
    private JButton bt;

    private JTable menuTable, orderTable;
    private DefaultTableModel orderModel;

    private int orderId = 1;

    public Project()
    {
        super("Online Restaurant Management System");
        setBounds(400,80,800,700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        panel = new JPanel();
        panel.setLayout(null);

        label1 = new JLabel("Welcome to Online Restaurant");
        label1.setBounds(310,5,250,20);
        panel.add(label1);

        img = new ImageIcon("res.png");
        label2 = new JLabel(img);
        label2.setBounds(300,25,200,100);
        panel.add(label2);

        label3 = new JLabel("Name:");
        label3.setBounds(10,135,80,20);
        panel.add(label3);

        tfName = new JTextField();
        tfName.setBounds(90,135,120,20);
        panel.add(tfName);

        label4 = new JLabel("Phone:");
        label4.setBounds(10,165,80,20);
        panel.add(label4);

        tfPhone = new JTextField();
        tfPhone.setBounds(90,165,120,20);
        panel.add(tfPhone);

        label5 = new JLabel("Choose Area:");
        label5.setBounds(10,195,100,20);
        panel.add(label5);

        String area[] = {"","Bashundhara","Kuril","Nikunja","Uttara"};
        cbArea = new JComboBox(area);
        cbArea.setBounds(150,195,120,20);
        panel.add(cbArea);

        label6 = new JLabel("Choose Restaurant:");
        label6.setBounds(10,225,130,20);
        panel.add(label6);

        String res[] = {"","Sultan Dine","Kacchi Bhai","KFC","Pizza Hut","Burger King","Chillox"};
        cbRestaurant = new JComboBox(res);
        cbRestaurant.setBounds(150,225,120,20);
        panel.add(cbRestaurant);

        label7 = new JLabel("Choose Food:");
        label7.setBounds(10,260,100,20);
        panel.add(label7);

        cb1 = new JCheckBox("Kacchi (250)");
        cb1.setBounds(120,260,150,20);
        panel.add(cb1);

        cb2 = new JCheckBox("Morog Polao (160)");
        cb2.setBounds(280,260,180,20);
        panel.add(cb2);

        cb3 = new JCheckBox("Teheri (200)");
        cb3.setBounds(120,285,150,20);
        panel.add(cb3);

        cb4 = new JCheckBox("Burger (100)");
        cb4.setBounds(280,285,150,20);
        panel.add(cb4);

        cb5 = new JCheckBox("Pizza (200)");
        cb5.setBounds(120,310,150,20);
        panel.add(cb5);

        cb6 = new JCheckBox("Fried Chicken (150)");
        cb6.setBounds(280,310,180,20);
        panel.add(cb6);

        cb7 = new JCheckBox("Soft Drinks (50)");
        cb7.setBounds(120,335,150,20);
        panel.add(cb7);

        cb8 = new JCheckBox("Burhani (120)");
        cb8.setBounds(280,335,150,20);
        panel.add(cb8);

        label9 = new JLabel("Coupon Code:");
        label9.setBounds(10,370,120,20);
        panel.add(label9);

        pf = new JPasswordField();
        pf.setBounds(150,370,120,20);
        panel.add(pf);

        label10 = new JLabel("Payment Method:");
        label10.setBounds(10,410,150,20);
        panel.add(label10);

        jb1 = new JRadioButton("Bkash");
        jb1.setBounds(150,410,80,20);
        panel.add(jb1);

        jb2 = new JRadioButton("Nagad");
        jb2.setBounds(240,410,80,20);
        panel.add(jb2);

        jb3 = new JRadioButton("Cash on Delivery");
        jb3.setBounds(330,410,150,20);
        panel.add(jb3);

        bg = new ButtonGroup();
        bg.add(jb1);
        bg.add(jb2);
        bg.add(jb3);

        bt = new JButton("Order");
        bt.setBounds(330,450,100,25);
        panel.add(bt);

        String[] col = {"Item","Price (Tk)"};
        String[][] data = {
            {"Kacchi","250 TK"},
            {"Morog Polao","160 TK"},
            {"Teheri","200 TK"},
            {"Burger","100 TK"},
            {"Pizza","200 TK"},
            {"Fried Chicken","150 TK"},
            {"Soft Drinks","50 TK"},
            {"Burhani","120 TK"}
        };
        menuTable = new JTable(data,col);
        JScrollPane sp1 = new JScrollPane(menuTable);
        sp1.setBounds(500,150,250,150);
        panel.add(sp1);

        String[] orderCol = {"Order ID","Name","Items","Total Price","Payment"};
        orderModel = new DefaultTableModel(orderCol,0);
        orderTable = new JTable(orderModel);
        JScrollPane sp2 = new JScrollPane(orderTable);
        sp2.setBounds(50,500,700,130);
        panel.add(sp2);

        // BUTTON ACTION
        bt.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e)
            {
                String name = tfName.getText();
                String items = "";
                int total = 0;

                if(cb1.isSelected()){ items+="Kacchi "; total+=250; }
                if(cb2.isSelected()){ items+="Morog Polao "; total+=160; }
                if(cb3.isSelected()){ items+="Teheri "; total+=200; }
                if(cb4.isSelected()){ items+="Burger "; total+=100; }
                if(cb5.isSelected()){ items+="Pizza "; total+=200; }
                if(cb6.isSelected()){ items+="Fried Chicken "; total+=150; }
                if(cb7.isSelected()){ items+="Soft Drinks "; total+=50; }
                if(cb8.isSelected()){ items+="Burhani "; total+=120; }

                String payment="";
                if(jb1.isSelected()) payment="Bkash";
                else if(jb2.isSelected()) payment="Nagad";
                else if(jb3.isSelected()) payment="Cash on Delivery";

                orderModel.addRow(new Object[]{
                    orderId, name, items, total+" Tk", payment
                });

                try{
                    FileWriter fw = new FileWriter("orders.txt",true);
                    fw.write("OrderID:"+orderId+", Name:"+name+
                             ", Items:"+items+", Total:"+total+
                             ", Payment:"+payment+"\n");
                    fw.close();
                }catch(Exception ex){}

                orderId++;
            }
        });

        add(panel);
    }
}
    


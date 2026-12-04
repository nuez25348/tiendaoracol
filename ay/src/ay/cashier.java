package ay;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class cashier extends JFrame implements ActionListener {
	Font prclF = new Font("SansSerif", Font.BOLD, 20);
    JTextField cty, pdc, prc;
    JTextArea prcl;
    JButton set, buy,buy2;
    JLabel pdcl,ctyl,tl;
    JFrame thn;
    public static cashier list;
    
    //ToChange the position of the products
    int pdcc, aprc, atprc;
    public String satprc="0";
    
    public void GUI() {
        setTitle("Lista de productos");
        setLayout(null);
        setBounds(650, 440, 500, 400);
        getContentPane().setBackground(Color.lightGray);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        cty = new JTextField();
        cty.setBounds(240, (pdcc * 40) + 30, 40, 40);
        add(cty);
        
        pdc = new JTextField();
        pdc.setBounds(30, (pdcc * 40) + 30, 200, 40);
        add(pdc);
        
        ctyl=new JLabel("Cantidad");
        ctyl.setBounds(230,10,100,30);
        add(ctyl);
        
        pdcl=new JLabel("Producto");
        pdcl.setBounds(50,10,100,30);
        add(pdcl);
        
        buy = new JButton("Ingresar");
        buy.setBounds(350, 240, 100, 50);
        add(buy);
        
        buy2=new JButton("Comprar");
        buy2.setBounds(350,300,100,50);
        add(buy2);
        buy2.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		if(list!=null) {
        			list.dispose();
        		}
        		dispose();
        		Ticket finalt=new Ticket();
        		finalt.tick(satprc);
        		finalt.setVisible(true);
        	}
        });
        
        tl=new JLabel("Total");
        tl.setBounds(350,10,100,30);
        add(tl);
        
        prc = new JTextField(satprc);
        prc.setBounds(300,30,200,40);
        prc.setEditable(false);
        buy.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (e.getSource() == buy) {
                	aprc=1;
                    String itm = pdc.getText();
                    if (itm.equals("Pan")) aprc = 10;
                    else if (itm.equals("Maruchan")) aprc = 20;
                    else if (itm.equals("Pollo Frito")) aprc = 280;
                    else if (itm.equals("Coca Cola 500ml")) aprc = 100;
                    else if (itm.equals("Gansito")) aprc = 25;
                    else if (itm.equals("Paleta")) aprc = 20;
                    else if (itm.equals("Pastel")) aprc = 2000;
                    else if (itm.equals("Yogurt Griego")) aprc = 100;
                    else if (itm.equals("Chicles")) aprc = 1;
                    else aprc = 0;
                    String scty = cty.getText();
                    int ccty = Integer.parseInt(scty);
                    atprc += aprc * ccty;
                    satprc = String.valueOf(atprc);
                    
                    if (itm.equals("Fruta de Mar") && ccty == 777){
                    	
                    }
                    
                    if (aprc!=0) {
                    	prc.setText(satprc);
                    	
                    	pdcc++;
                    	
                    	cty.setEditable(false);
                        cty = new JTextField();
                        cty.setBounds(240, (pdcc * 40) + 30, 40, 40);
                        add(cty);
                        
                        pdc.setEditable(false);
                        pdc = new JTextField();
                        pdc.setBounds(30, (pdcc * 40) + 30, 200, 40);
                        add(pdc);
                    	
                    } else {
                    	prc.setText("Error, producto no encontrado");
                    }
                    add(prc);
                    prc.setEnabled(true);
                }
                revalidate();
                repaint();
            }
        });
    }
    
    public void pdclist() {
    	setTitle("Lista de precios (Nombre completo para validar)");
    	setLayout(null);
    	setBounds(350,340,300,500);
    	prcl=new JTextArea("Pan: $10\nMaruchan: $20\nPollo Frito: $280\nCoca Cola 500ml: $100\nGansito: $25\nPaleta: $20\nPastel: $2000\nYogurt Griego: $100\nChicles: $1");
    	prcl.setBounds(0,0,300,500);
    	prcl.setFont(prclF);
    	add(prcl);
    }
    
    public static void main(String[] args) {
    	cashier thn = new cashier();
        thn.GUI();
        thn.getContentPane().setBackground(Color.lightGray);
        thn.setVisible(true);
        
        list=new cashier();
        list.pdclist();
        thn.getContentPane().setBackground(Color.lightGray);
        list.setVisible(true);
    }

	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		
	}
}

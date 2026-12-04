package ay;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Ticket extends JFrame implements ActionListener{
	JLabel tfb;
	JButton finish;
	JComboBox<String> pays;
	DrawPanel Drawing;
	public void tick(String satprc) {
		setLayout(null);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(500,500,400,250);
		
		tfb=new JLabel("Gracias por comprar, su precio a pagar sería de: $"+satprc);
		tfb.setBounds(10,10,400,30);
		add(tfb);
		
		pays=new JComboBox<String>();
		pays.addItem("Tarjeta de Credito");
		pays.addItem("Tarjeta de Debito");
		pays.addItem("Efectivo");
		pays.setBounds(10,50,200,30);
		add(pays);
		
		finish=new JButton("Finalizar");
		finish.setBounds(220,50,100,30);
		finish.addActionListener(this);
		add(finish);
		
		Drawing=new DrawPanel();
		Drawing.setBounds(260,80,130,130);
		add(Drawing);
	}
	
	class DrawPanel extends JPanel{
		@Override
		protected void paintComponent(Graphics g) {
			super.paintComponent(g);
			
			
			
			//Head
			g.drawOval(0, 3, 123, 83);
			
			//Previous Head Attempt
			//g.drawArc(0, 5, 82, 80, 90, 180);
			//g.drawArc(40, 3, 82, 80, 270, 180);
			//g.drawLine(42,5,80,3);
			//g.drawLine(42,84,80,82);
			
			//Eyes1
			g.fillOval(24,32,32,26);
			g.fillOval(72, 31, 32, 26);
			
			//Mouth
			g.drawLine(57, 68, 73, 68);
			g.drawLine(57, 69, 73, 69);
			g.drawLine(57, 70, 73, 70);
			
			//Legs
			g.drawArc(42, 61, 27, 69, 180, 180);
			g.drawArc(69, 61, 22, 69, 180, 180);
			g.drawArc(90, 76, 13, 44, 180, 180);
			g.drawArc(108, 76, 18, 49, 180, 180);
			
			//Body
			g.drawLine(103, 102,108,102);
			g.drawLine(42, 97,41,86);
			g.drawLine(126, 102, 126, 88);
			g.drawLine(126, 88, 120, 81);
			g.drawLine(120, 81, 101, 78);
			//Eyes2
			g.setColor(Color.white);
			int eye1x[]= {35,32,33,37,40};
			int eye1y[]= {38,42,44,43,39};
			g.fillPolygon(eye1x,eye1y,5);
			
			int eye2x[]= {85,81,82,87,88};
			int eye2y[]= {38,41,43,43,39};
			g.fillPolygon(eye2x,eye2y,5);
			
			//Eraser
			g.drawLine(19, 104, 69, 96);
			g.drawLine(90, 102, 90, 96);
			g.drawLine(91, 102, 91, 96);
			g.drawLine(103, 102, 103, 98);
		}
	}
	
	public static void main(String[] args) {
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if(e.getSource()==finish) {
			this.dispose();
		}
	}

}

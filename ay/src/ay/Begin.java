package ay;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.event.*;

public class Begin extends JFrame implements ActionListener, ChangeListener {
    Font TitleFont = new Font("Ink Free", Font.ITALIC, 20);
    
    //first window objects
    JFrame fst;
    JLabel pres1, pres2, pres3;
    JButton enterf;
    JCheckBox enter;
    
    //second window objects wa
    JFrame scd;
    JLabel istt1, istt2, istt3;
    JButton fin;
    
    //First window, the introduction ou
    public void fst() {
        setTitle("Introducción");
        setLayout(null);
        setBounds(650, 440, 500, 300);
        
        pres1 = new JLabel("Bienvenido a la ventana de autopago");
        pres1.setBounds(100, 40, 400, 30);
        pres1.setForeground(Color.white);
        pres1.setFont(TitleFont);
        add(pres1);
        
        pres2 = new JLabel("Para continuar acepte nuestros Términos y Condiciones");
        pres2.setBounds(90, 100, 400, 30);
        pres2.setForeground(Color.white);
        add(pres2);
        
        enter = new JCheckBox();
        enter.setBounds(240, 150, 20, 20);
        enter.setBackground(Color.gray);
        add(enter);
        enter.addChangeListener(this);
        
        enterf = new JButton("Ingresar");
        enterf.setBounds(200, 170, 100, 50);
        enterf.setEnabled(false);
        add(enterf);
        enterf.addActionListener(this);
    }
    
    //Second window, the instructions wasawasa
    public void Ins() {
        setTitle("Instrucciones");
        setLayout(null);
        setBounds(650, 440, 500, 400);
        
        istt1 = new JLabel("A su izquierda estará la lista de compras");
        istt1.setBounds(30, 50, 300, 30);
        istt1.setForeground(Color.white);
        add(istt1);
        
        istt2 = new JLabel("Coloque su producto y la cantidad, el precio es automático");
        istt2.setBounds(30, 150, 300, 30);
        istt2.setForeground(Color.white);
        add(istt2);
        
        istt3 = new JLabel("Presione el botón 'añadir' para añadir otro producto");
        istt3.setBounds(30, 250, 300, 30);
        istt3.setForeground(Color.white);
        add(istt3);
        
        fin = new JButton("Comenzar compra");
        fin.setBounds(300, 300, 150, 30);
        fin.addActionListener(this);
        add(fin);
    }
    
    public static void main(String[] args) {
        Begin pres = new Begin();
        pres.fst();
        pres.getContentPane().setBackground(Color.gray);
        pres.setVisible(true);
        pres.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == enterf) {
            this.dispose();
            Begin pres = new Begin();
            pres.Ins();
            pres.getContentPane().setBackground(Color.gray);
            pres.setVisible(true);
            pres.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        }
        if (e.getSource() == fin) {
            this.dispose();
            cashier.main(null);
        }
    }
    
    @Override
    public void stateChanged(ChangeEvent e) {
        if (enter.isSelected()) {
            enterf.setEnabled(true);
        } else {
            enterf.setEnabled(false);
        }
    }
}

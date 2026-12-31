import javax.swing.*;
import javax.swing.plaf.SliderUI;
import java.awt.*;
public class Vue extends JFrame {

    public JPanel panneauColore = new JPanel();
    public JLabel etiqCouleur = new JLabel();
    public JPanel panneauChoix = new JPanel();
    public JPanel panneauButton = new JPanel();
    public JPanel panneauSlider = new JPanel();
    public Modele modele;

    public Controleur controleur;

    public void miseAJour(){
        panneauColore.setBackground(modele.getValeur());
    }

    public Vue() {
        this.setTitle("Palette");
        this.setSize(800,600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        getContentPane().setLayout(new GridLayout(1,2));

        JButton mem = new JButton("Mémoriser");
        JButton rap = new JButton("S’en rappeler");
        JButton com = new JButton("Complementaire");
        JSlider r = new JSlider(0,250);
        r.setName("Red");
        JSlider g = new JSlider(0,250);
        g.setName("Green");
        JSlider b = new JSlider(0,250);
        b.setName("Blue");

        r.setMinorTickSpacing(0);
        r.setMajorTickSpacing(250);
        g.setMinorTickSpacing(0);
        g.setMajorTickSpacing(250);
        b.setMinorTickSpacing(0);
        b.setMajorTickSpacing(250);
        r.setPaintTicks(true);
        g.setPaintTicks(true);
        b.setPaintTicks(true);
        r.setPaintLabels(true);
        g.setPaintLabels(true);
        b.setPaintLabels(true);




        panneauButton.setLayout(new GridLayout(1,3));
        panneauButton.add(mem);
        panneauButton.add(rap);
        panneauButton.add(com);
        panneauSlider.setLayout((new GridLayout(3,1)));
        panneauSlider.add(r,BorderLayout.CENTER);
        panneauSlider.add(g,BorderLayout.CENTER);
        panneauSlider.add(b,BorderLayout.CENTER);

        panneauChoix.setLayout(new BorderLayout(2,1));

        panneauChoix.add(panneauSlider,BorderLayout.CENTER);
        panneauChoix.add(panneauButton,BorderLayout.SOUTH);

        getContentPane().add(panneauChoix);


        panneauColore.setBackground(new Color(0,255,0));
        this.getContentPane().add(panneauColore);
        etiqCouleur.setText("Vert");
        panneauColore.add(etiqCouleur);
        panneauColore.setLayout(new BorderLayout());
        etiqCouleur.setHorizontalAlignment(SwingConstants.CENTER);
        panneauColore.add(etiqCouleur,BorderLayout.CENTER);
        getContentPane().setLayout(new GridLayout(1,2));



    }


}

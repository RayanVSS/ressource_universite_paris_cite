import javax.swing.*;
import javax.swing.event.MouseInputAdapter;
import javax.swing.event.MouseInputListener;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.util.Random;

public class Cadre extends JFrame
{


    class Modele extends JFrame{

        Color couleur;
        public Modele(){
            Random random1=new Random();
            Random random2=new Random();
            Random random3=new Random();
            couleur = new Color(random1.nextInt(10)+1,random2.nextInt(10)+1,random3.nextInt(10)+1);
        }
    }

    class Carre extends JPanel
    {

        class Listener extends MouseInputAdapter
        {
            int xl, yl;

            public void mousePressed(MouseEvent e)
            {
                // On enregistre les valeurs de souris pour utiliser dans les calculs de delta
                xl = e.getX();
                yl = e.getY();
                pressShrink();
            }

            public void mouseReleased(MouseEvent e)
            {
                // Rendre le carré plus grand
                pressGrow();
            }

            public void mouseDragged(MouseEvent e)
            {
                // On calcule les deltas pour bouger le carré fluidement
                int dx = e.getX() - xl;
                int dy = e.getY() - yl;
                setPosDelta(dx, dy); // Set pos de carré
            }
        }

        int x = 100, y = 200, width = 50, height = 50;

        public Carre()
        {
            this.setBounds(x, y, width, height);
            this.setBackground(Color.BLUE);
            panel.add(this); // Ajouter le carré dans le panel principale

            // Ajout de listener de souris
            Listener listener = new Listener();
            this.addMouseListener(listener);
            this.addMouseMotionListener(listener);
        }

        public void setPosDelta(int dx, int dy)
        {
            // Changer sa pos avec des deltas
            this.x = x + dx;
            this.y = y + dy;
            this.setLocation(x, y);
        }

        public void pressShrink()
        {
            // Rendre plus petit le carré
            this.setLocation(x + 5, y + 5);
            this.setSize(width - 10, height - 10);
        }

        public void pressGrow()
        {
            // Rendre plus grand le carré
            this.setLocation(x - 5, y - 5);
            this.setSize(width, height);
        }
    }

    JPanel panel = new JPanel();
    public Cadre()
    {
        panel.setLayout(null);
        getContentPane().add(panel);
        Carre carre = new Carre();
    }


}



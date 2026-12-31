import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

public class ImageEditView extends JFrame {
    JButton cutButton,undoButton,redoButton;
    ImagePane imagePane;
    ImageEditModel model;
    class ImagePane extends JPanel {

        Selection selection = new Selection();

        public ImagePane() {
            setPreferredSize(new Dimension(model.getImage().getWidth(), model.getImage().getHeight()));
            addMouseListener(selection);
            addMouseMotionListener(selection);

             class Selection extends MouseAdapter implements MouseListener{
                int x, y, height, weigth;

                Rectangle getRectangle(){
                    return new Rectangle(x,y,height,weigth);
                }

                void mousePressed(MouseEvent event){
                    if(event.getButton() == MouseEvent.BUTTON1){
                        Point point = event.getPoint();
                        x = point.x;
                        y = point.y;
                        
                    }

                }
            }
        }

        public void paintComponent(Graphics g) {
            super.paintComponent(g);
            g.drawImage(model.getImage(), 0, 0, this);
            ((Graphics2D) g).draw(selection.getRectangle());
        }
    }
}

import javax.swing.*;

public class Main {
    public static void main(String[] args) {


        javax.swing.SwingUtilities.invokeLater(
                new Runnable() {
                    public void run() {
                        Cadre test = new Cadre();

                        test.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                        test.setSize(600,600);
                        test.setVisible(true);

                    }
                }
        );


    }
}
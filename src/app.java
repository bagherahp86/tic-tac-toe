import javax.swing.*;
import java.awt.*;
import java.util.Random;
public class app extends JFrame{
    public JLabel mylabel;
    public String turn;
    public app(String title){
        super();
        this.setLayout(new BorderLayout());
        this.setSize(315,450);
        JOptionPane.showMessageDialog(null,"WELCOME! \n IT's BAGHER'S FIRST GUI PROJECT \n HOPE YOU ENJOY MY FRIEND!","HELLO!",JOptionPane.PLAIN_MESSAGE);
        //lbl
        mylabel=new JLabel("HELLO1",SwingConstants.CENTER);
        Random rnd=new Random();
        if(rnd.nextInt(2)==0){
            turn="X";
            mylabel.setText("X round !");
        }
        else{
            turn="O";
            mylabel.setText("O round !");
        }
        this.add(mylabel,BorderLayout.SOUTH);
        this.setResizable(false);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setVisible(true);
    }
    public void checkStatus(){
        if("X".equals(turn)){
            mylabel.setText("X round !");
        } else if ("O".equals((turn))) {
            mylabel.setText("O round !");
        }
    }
}
class panel extends JPanel{
    @Override
    public void paintComponent(Graphics g){
        g.drawLine(15,360,285,360);
    }
}

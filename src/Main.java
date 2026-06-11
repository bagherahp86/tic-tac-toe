import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
public class Main {
    public static boolean Status=false;
    public static boolean draw=false;
    public static void main(String[] args) {
        app myapp = new app("TIC_TAC_TOE");
        panel jp= new panel();
        jp.setLayout(new GridLayout(3, 3));
        JButton[] buttons = new JButton[9];
        for (int i = 0; i < 9; i++) {
            buttons[i] = new JButton();
            buttons[i].setBorder(BorderFactory.createLoweredBevelBorder());
            buttons[i].setText("");
            jp.add(buttons[i]);
            final int copy=i;
            String[] Options={"Ok","Play Again"};

            buttons[copy].addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    String currentplyr=myapp.turn;
                    if (!jbutton_extended.isEpty(buttons[copy]) || Status) {
                        return;
                    }
                    else if("X".equals(myapp.turn)&&(jbutton_extended.isEpty(buttons[copy]))&&(!Status)){
                        buttons[copy].setText("X");
                        myapp.turn="O";
                        myapp.checkStatus();
                    }else if ("O".equals(myapp.turn)&&(jbutton_extended.isEpty(buttons[copy]))&&(!Status)){
                        buttons[copy].setText("O");
                        myapp.turn="X";
                        myapp.checkStatus();
                    }
                    else if(!Status) {
                        for(int j=0;j<9;j++){
                            if(!jbutton_extended.isEpty(buttons[j])){
                                draw=true;
                                break;
                            }
                        }
                    }
                    else if(draw){
                        JOptionPane.showMessageDialog(null, "LOOKS LIKE IT'S DRAW!", "DRAW", JOptionPane.DEFAULT_OPTION);
                    }
                    isWinner(buttons);
                    int choice=-10;
                    if(Status){
                        choice=JOptionPane.showOptionDialog(null,"CONGRATS MR/MS"+currentplyr+"\nYOU WON! :)","I GUESS WE'VE GOT A WINNER",JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE,null,Options,Options[0]);
                    }

                    if(choice==1){
                        for(int j=0;j<9;j++){
                            buttons[j].setText("");
                            Status=false;
                            myapp.turn=currentplyr;
                        }
                    }
                }
            });
            buttons[i].setVisible(true);
        }
        myapp.add(jp,BorderLayout.CENTER);
        myapp.revalidate();
        myapp.repaint();
    }
    public static void isWinner(JButton[] jbtn){
            for(int i=0 ;i<=6;i+=3){
                if((jbutton_extended.isX(jbtn[i]) && jbutton_extended.isX(jbtn[i+1]) && jbutton_extended.isX(jbtn[i+2])) ||
                        (jbutton_extended.isO(jbtn[i]) && jbutton_extended.isO(jbtn[i+1]) && jbutton_extended.isO(jbtn[i+2]))) {Status = true;return;
                }
            }
            for(int i=0; i<=2;i++){
                if((jbutton_extended.isX(jbtn[i]) && jbutton_extended.isX(jbtn[i+3]) && jbutton_extended.isX(jbtn[i+6])) ||
                        (jbutton_extended.isO(jbtn[i]) && jbutton_extended.isO(jbtn[i+3]) && jbutton_extended.isO(jbtn[i+6]))) {Status = true;return;
                }
            }
            if((jbutton_extended.isX(jbtn[0]) && jbutton_extended.isX(jbtn[4]) && jbutton_extended.isX(jbtn[8])) ||
                    (jbutton_extended.isO(jbtn[2]) && jbutton_extended.isO(jbtn[4]) && jbutton_extended.isO(jbtn[6]))) {Status = true;}

        }


}
class jbutton_extended extends JButton{
    public static boolean isEpty(JButton btn){
        return btn.getText().equals("");
       }
    public static boolean isX(JButton btn){
       return btn.getText().equals("X");
    }
    public static boolean isO(JButton btn){
        return btn.getText().equals("O");
    }

}

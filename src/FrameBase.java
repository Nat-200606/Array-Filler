import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.io.File;
import java.io.IOException;

public class FrameBase extends JFrame implements ActionListener, KeyListener {
    JLabel[][] matriz = new JLabel[3][3];
    JLabel diagonal;
    ButtonBase adicionar;
    JTextField text;
    int x = 0;
    int y = 0;
    FrameBase() throws IOException, FontFormatException {

        Font font = Font.createFont(Font.TRUETYPE_FONT, new File("Minecraft.ttf")).deriveFont(35f);

        this.setLayout(null);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.getContentPane().setBackground(Color.DARK_GRAY);
        this.setResizable(false);
        this.setTitle("Matriz");
        this.setLocation(360, 40);
        this.setSize(640, 680);

        JPanel panel = new JPanel(new GridLayout(4,4,20,20));
        panel.setBounds(120,270,400,450);
        panel.setOpaque(false);

        for (y = 0; y < 3; y++){

            for (x = 0; x < 3; x++){
                matriz[x][y] = new JLabel((x+1)+"/"+(y+1));
                matriz[x][y].setFont(font);
                matriz[x][y].setForeground(Color.BLACK);
                matriz[x][y].setBackground(Color.GRAY);
                matriz[x][y].setOpaque(true);
                matriz[x][y].setHorizontalAlignment(SwingConstants.CENTER);
                panel.add(matriz[x][y]);
            }
        }
        x = 0;
        y = 0;


        diagonal = new JLabel();

        text = new JTextField();
        text.setBounds(220,50,200,70);
        text.setFont(font);
        text.setBackground(Color.GRAY);
        text.setForeground(Color.BLACK);
        text.setHorizontalAlignment(SwingConstants.CENTER);
        text.addKeyListener(this);
        text.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY)
        );

        adicionar = new ButtonBase("Adicionar");
        adicionar.setFont(font);
        adicionar.addActionListener(this);
        adicionar.setLocation(190,130);

        this.add(adicionar);
        this.add(text);
        this.add(panel);
        this.setVisible(true);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == adicionar){
            matriz[x][y].setText(text.getText());
            text.setText("");

            x++;
            if (x == 3 && y != 3){
                x = 0;
                y++;
            }
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {

    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == 10){
            adicionar.doClick();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
    }
}

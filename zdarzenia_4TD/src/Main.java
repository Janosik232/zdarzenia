import java.awt.*;
import java.awt.event.*;
import javax.swing.*;


public class Main extends JFrame {
    private JTextArea log;
    private JButton clearbtn;
    private  int[] charCount = new int[65536];

    public Main() {
        super("zdarzenia");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 400);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        log = new JTextArea();
        log.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(log);

        clearbtn = new JButton("Wyczyść logi");
        add(scrollPane, BorderLayout.CENTER);
        add(clearbtn, BorderLayout.SOUTH);
        clearbtn.addActionListener(new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                log.setText("");
                for (int i = 0; i< charCount.length; i++){
                    charCount[i] = 0;
                }
            }
        });
        log.addMouseListener(new MouseAdapter(){
            @Override
            public void mouseClicked(MouseEvent e){
                log("MYSZ: Kliknięcie w: [" + e.getX() + "], [" + e.getY() + "]");
            }
        });
        log.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();
                charCount[c]++;
                log("KLAWISZ: Wpisano: '" + c + "' (" + charCount[c] + " raz/y)");
            }
        });
        addWindowListener(new WindowAdapter() {
            public void zamykanieOkna(WindowEvent e){
                int opcja = JOptionPane.showConfirmDialog(
                        Main.this,
                            "Czy chcesz zamknąć app?",
                        "Potwierdzenie",
                        JOptionPane.YES_NO_OPTION
                );
                if (opcja == JOptionPane.YES_OPTION){
                    dispose();

                }
            }
        });
        setVisible(true);
    }

    private void log(String text) {
        log.append(text + "\n");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Main::new);
    }
}
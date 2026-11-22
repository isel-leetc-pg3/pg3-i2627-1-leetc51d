package slides.streamsIO;

import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.*;

public class UniversalTextViewer extends JPanel {
    public UniversalTextViewer(String filename, String enc) {
        setLayout(new BorderLayout());
        JTextArea textArea = new JTextArea(40,80);
        textArea.setEditable(false);
        textArea.setFont(new Font("Monospaced", Font.BOLD, 16));
        add(new JScrollPane(textArea), BorderLayout.CENTER);
        try (BufferedReader in = new BufferedReader(new InputStreamReader(new FileInputStream(filename), enc))) {
            String line;
            while ((line = in.readLine()) != null)
                textArea.append(line + '\n');
        }
        catch(IOException e) {
            System.out.println(e);
        }
    }

    public static void main(String[] args) {
        if (args.length >= 2) {
            JFrame frame = new JFrame();
            frame.setTitle("Universal text viewer: " + args[0] + " [" + args[1] + ']');
            frame.getContentPane().setLayout(new BorderLayout());
            frame.getContentPane().add(new UniversalTextViewer(args[0], args[1]), BorderLayout.CENTER);
            frame.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosing(WindowEvent e) {
                    System.exit(0);
                }
            });
            frame.setSize(600, 400);
            frame.setVisible(true);
        }
        else System.out.println("Specify filename (arg0) and enconding (arg1)");
    }
}

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.File;

public class RecursiveListerFrame extends JFrame {

    JPanel mainPnl, topPnl, centerPnl, bottomPnl;

    JLabel titleLbl;
    JTextArea displayTA;
    JScrollPane scroller;

    JButton startBtn, quitBtn;

    public RecursiveListerFrame() {
        setTitle("Recursive File Lister");
        setSize(700, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        mainPnl = new JPanel(new BorderLayout(10, 10));
        mainPnl.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        createTopPanel();
        createCenterPanel();
        createBottomPanel();

        mainPnl.add(topPnl, BorderLayout.NORTH);
        mainPnl.add(centerPnl, BorderLayout.CENTER);
        mainPnl.add(bottomPnl, BorderLayout.SOUTH);

        add(mainPnl);
    }

    private void createTopPanel() {
        topPnl = new JPanel();
        titleLbl = new JLabel("Recursive File Lister");
        titleLbl.setFont(new Font("SansSerif", Font.BOLD, 24));
        topPnl.add(titleLbl);
    }

    private void createCenterPanel() {
        centerPnl = new JPanel(new BorderLayout());
        displayTA = new JTextArea();
        displayTA.setEditable(false);
        displayTA.setFont(new Font("Monospaced", Font.PLAIN, 13));

        scroller = new JScrollPane(displayTA);
        centerPnl.add(scroller, BorderLayout.CENTER);
    }

    private void createBottomPanel() {
        bottomPnl = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 5));

        startBtn = new JButton("Start");
        startBtn.setFont(new Font("SansSerif", Font.PLAIN, 16));
        startBtn.addActionListener((ActionEvent ae) -> chooseDirectory());

        quitBtn = new JButton("Quit");
        quitBtn.setFont(new Font("SansSerif", Font.PLAIN, 16));
        quitBtn.addActionListener((ActionEvent ae) -> System.exit(0));

        bottomPnl.add(startBtn);
        bottomPnl.add(quitBtn);
    }

    private void chooseDirectory() {
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Select a Directory to List");
        chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
        chooser.setCurrentDirectory(new File(System.getProperty("user.dir")));

        int result = chooser.showOpenDialog(this);

        if (result == JFileChooser.APPROVE_OPTION) {
            File selectedDir = chooser.getSelectedFile();
            displayTA.setText(""); // Clear previous output
            displayTA.append("Root Directory: " + selectedDir.getAbsolutePath() + "\n");
            displayTA.append("------------------------------------------------------------\n");
            listFilesRecursive(selectedDir);
        }
    }

    private void listFilesRecursive(File dir) {
        File[] files = dir.listFiles();

        if (files != null) {
            for (File file : files) {
                if (file.isDirectory()) {
                    displayTA.append("[DIR]  " + file.getAbsolutePath() + "\n");
                    listFilesRecursive(file);
                } else {
                    displayTA.append("       " + file.getAbsolutePath() + "\n");
                }
            }
        }
    }
}
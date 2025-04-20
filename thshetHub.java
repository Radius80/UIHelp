import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagLayout;
import java.awt.event.ActionEvent;
import javax.swing.*;

public class thshetHub {
    private JTextArea txt_terminal;
    public static void main(String[] args) {
        //SwingUtilities.invokeLater(() -> {
        //    
        //    JFrame frame = new JFrame("Debug Helper");
        //    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        //    frame.setSize(3200,3200);
        //    frame.setLocationRelativeTo(null); 
        //    frame.setLayout(null); // Allows manual positioning
        //    frame.getContentPane().setBackground(Color.gray);
        //    JPanel pnl_up = pnl_UPanel();
        //    JPanel pnl_choose = fpnl_ChooseCase();
        //
        //    frame.add(pnl_up);
        //    frame.add(pnl_choose);
        //
        //    frame.getContentPane().setBackground(Color.gray);
        //    frame.setVisible(true);            
        //});
    }
    
    public thshetHub() {
        txt_terminal = null;
        SwingUtilities.invokeLater(() -> {
            
            JFrame frame = new JFrame("Debug Helper");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(3200,3200);
            frame.setLocationRelativeTo(null); 
            frame.setLayout(null); // Allows manual positioning
            frame.getContentPane().setBackground(Color.gray);
            JPanel pnl_up = pnl_UPanel();
            JPanel pnl_choose = fpnl_ChooseCase();

            frame.add(pnl_up);
            frame.add(pnl_choose);

            frame.getContentPane().setBackground(Color.gray);
            frame.setVisible(true);            
        });
    }

    /**
     * Makes a green button with lightgreen letters
     * @param xPos x position
     * @param yPos y position
     * @param w width
     * @param h hight
     * @param btnText Text to be displayed on the button
     * @return The button object.
     */
    public  JButton thshetButton(int xPos, int yPos, int w, int h, String btnText) {
            Color clr_DarkGreen = new Color(21, 72, 51);
            JButton btn_display = new JButton();
            btn_display.setBackground(clr_DarkGreen);
            btn_display.setBounds(xPos, yPos, w, h);
            btn_display.setLayout(new GridBagLayout());
            btn_display.setForeground(Color.green);
            btn_display.setText(btnText);
            btn_display.setFont(new Font("Ariel", Font.BOLD, 24));
            return btn_display;
        }

    /**
     * Makes the label frame
     * @param yDown Y position
     * @param xR x position
     * @param labelname Text of the label.
     * @return Panel object with label text.
     */
    public  JPanel labelonFrame(int yDown, int xR, String labelname) {
            JPanel panel1 = new JPanel();
            panel1.setBackground(Color.gray);
            panel1.setBounds(xR, yDown, 100, 50); 
            panel1.setLayout(new GridBagLayout());
            
            JLabel lbl_cmdline = new JLabel(labelname);
            //lbl_fuckYou.setBackground(Color.BLACK);
            lbl_cmdline.setForeground(Color.yellow);
            lbl_cmdline.setFont(new Font("Ariel", Font.ITALIC, 24));
            panel1.add( lbl_cmdline );
            return panel1;
        }


    public  JTextArea txt_ALine(int yDown, String defaultS) {
            JTextArea txt_tst_Oneline = new JTextArea();
            txt_tst_Oneline.setBackground(Color.darkGray);
            txt_tst_Oneline.setBounds(200, yDown, 600, 100);
            txt_tst_Oneline.setLayout(new GridBagLayout());
            txt_tst_Oneline.setForeground(Color.GREEN); 
            txt_tst_Oneline.setText(defaultS);
            txt_tst_Oneline.setFont(new Font("Ariel", Font.BOLD, 24));

            return txt_tst_Oneline;
        }        

    /**
     * The upper part of the GUI
     * @return the pannel that will be displayed on the panel
     */
    public  JPanel pnl_UPanel() {
            JPanel pnl_upR = new JPanel();
            pnl_upR.setBounds(10, 10, 2370, 230); 
            pnl_upR.setLayout(null);
            //Keraidon for scarlet so I don't have to use scarlet            
            Color clr_Ker = new Color(165, 146, 157);
            pnl_upR.setBackground(clr_Ker);

            //frame add1
            JPanel pnl_lbl_cmd = labelonFrame(10, 10, "cmd:");
            //frame add2
//            JTextArea txt_Terminal = new JTextArea();
            txt_terminal = new JTextArea();

            txt_terminal.setBackground(Color.BLACK);
            txt_terminal.setBounds(200, 10, 2000, 100);
            txt_terminal.setLayout(new GridBagLayout());
            txt_terminal.setForeground(Color.GREEN); 
            txt_terminal.setText("git Current command line -m 'kill me'");
            txt_terminal.setFont(new Font("Ariel", Font.BOLD, 24));
            //frame add3
            JButton btn_ch_everything = thshetButton(200, 120, 600, 100, "Check everything ^V^");
            JButton btn_ch_Style = thshetButton(810, 120, 600, 100, "Check Style");

            RRRthsheta thsh = new RRRthsheta();
            String str_Stylecmd = "java -jar style/checkstyle-10.20.1-all.jar -c=style/stylespec.xml ./src/*.java";
            Action act_Style = bashAction( str_Stylecmd, "Check Style");
            btn_ch_Style.setAction(act_Style);
            
            JButton btn_ch_AllTestCases = thshetButton(1430, 120, 600, 100, "Check TestCases");

            pnl_upR.add(pnl_lbl_cmd);
            pnl_upR.add(txt_terminal);
            pnl_upR.add(btn_ch_everything);
            pnl_upR.add(btn_ch_Style);
            pnl_upR.add(btn_ch_AllTestCases);

            return pnl_upR;
        }

    /**
     * lower part of the GUI
     * @return The panel on the lower part
     */
    public  JPanel fpnl_ChooseCase() {
            RRRthsheta shet = new RRRthsheta();
            JPanel pnl_ch = new JPanel();
            JPanel jpnl_lbl_iLine = labelonFrame( 10, 740,  "input:");
            pnl_ch.setBounds(10, 260, 2370, 1200 );
            pnl_ch.setLayout(null);            
            Color clr_Mer = new Color(146, 146, 165);
            pnl_ch.setBackground(clr_Mer);

            JTextArea txt_multipleLines = new JTextArea();
            txt_multipleLines.setBackground(Color.DARK_GRAY);
            txt_multipleLines.setBounds(740, 70, 1400, 1000);
            txt_multipleLines.setLayout(new GridBagLayout());
            txt_multipleLines.setForeground(Color.GREEN); 
            txt_multipleLines.setText("MultipleLines");
            txt_multipleLines.setFont(new Font("Ariel", Font.BOLD, 24));
            //140 54 29 dark green r21 g72 b51
            //Buttons

            String[] caseItems = {"SH1_01", "SH1_02", "SH2_01",
             "SH3_01", "SH4_01", "SH5_01", "SH6_01", "SH6_02","P1_01", 
            "P1_01", "P1_02", "P1_03", "P1_04", "P1_05",
            "P2_01", "P2_02", "P2_03", "P2_04", "P2_05",};

            JComboBox<String> cbx_Cases = new JComboBox<>(caseItems);
            cbx_Cases.setBackground(Color.DARK_GRAY);
            cbx_Cases.setBounds(20, 70, 600, 100);
            cbx_Cases.setLayout(new GridBagLayout());
            cbx_Cases.setForeground(Color.GREEN); 
            cbx_Cases.setFont(new Font("Ariel", Font.BOLD, 24));


            JButton btn_Go = thshetButton(630, 70, 100, 100,"GO");
            
            cbx_Cases.addActionListener(e -> {
                RRRthsheta thsh = new RRRthsheta();
                String selected = (String) cbx_Cases.getSelectedItem();
                String display = shet.thshContents(selected);
                String s1 = "cd ~";
                s1 = s1 + " \n" + "cd Documents/repos/22006710-RW214-project/";
                s1 = s1 + " \n" + "python3 -m venv .venv";
                s1 = s1 + " \n" + "source .venv/bin/activate";
                s1 = s1 + " \n" + "pip install -r requirements.txt";
                s1 = s1 + " \n" + "python3 tests/testscript.py --test-prefixes";
                s1 = s1 + " " + selected;
            
                txt_terminal.setText("python3 tests/testscript.py --test-prefixes " + selected);
                txt_multipleLines.setText(display);
                Action act_Go = bashAction( s1, "Go");
                btn_Go.setAction(act_Go);
            });

            pnl_ch.add(jpnl_lbl_iLine);
            pnl_ch.add(txt_multipleLines);
            pnl_ch.add(cbx_Cases);
            pnl_ch.add(btn_Go);
            
            return pnl_ch;
        }

        //GCD is not the same as mod 
        // mod is used calculating the GCD

    public  Action bashAction(String cmdStrA, String BtnName) {
        String str_FilePath = "Documents/repos/22006710-RW214-project/src/";
        String str_Ppath = "Documents/repos/22006710-RW214-project/";
        
        Action myAction = new AbstractAction(BtnName) {
            @Override
            public void actionPerformed(ActionEvent e) {
            RRRthsheta thsh = new RRRthsheta();
            thsh.doCommand("cd ~\n rm -f " + str_FilePath + "*");
            thsh.doCommand("cd ~\n cp Documents/repos/Tests/src/* " + str_FilePath);
            thsh.doCommand("cd " + str_FilePath + "\n rm -f QPtestMethods.java" );
            thsh.doCommand("cd ~\n cd " + str_Ppath + "\n" + cmdStrA );
            txt_terminal.setText("cd ~\n cd " + str_Ppath + "\n" + cmdStrA);            
            }
        };
        return myAction;
    }
}

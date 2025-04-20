import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.util.Scanner;


public class RRRthsheta {    
    
    public static void main(String[] args) {
        thshetHub hub = new thshetHub();
    }
/**
 * It returns the lines of text inside the spesified textfile
 * @param code The prefix that spesifies which file to open. Example SH2_01
 * @return The string of text that is in the textfile spesified
 */
 public static String thshContents( String code) {
    String line = "";
    String output = "";
    try {
        String sh2In = "/home/darius/Documents/repos/22006710-RW214-project/tests/cases/" + code + ".in";
        File sh2f = new File(sh2In);
        Scanner tstScan = new Scanner(sh2f);
        while(tstScan.hasNextLine()) {
            line = tstScan.nextLine();
            output = output + line + "\n";
        }          
    } catch (Exception e) {
        System.out.println(e);
    }

    return output;
}
 
//public static Action bashAction(String cmdStrA, String BtnName) {
//    String str_FilePath = "Documents/repos/22006710-RW214-project/src/";
//    String str_Ppath = "Documents/repos/22006710-RW214-project/";
//    Action myAction = new AbstractAction(BtnName) {
//        @Override
//        public void actionPerformed(ActionEvent e) {
//            doCommand("cd ~\n rm -f " + str_FilePath + "*");
//            doCommand("cd ~\n cp Documents/repos/Tests/src/* " + str_FilePath);
//            doCommand("cd " + str_FilePath + "\n rm -f QPtestMethods.java" );
//            doCommand("cd ~\n cd " + str_Ppath + "\n" + cmdStrA );
//        }
//    };
//    return myAction;
//}

/**
 * peforms command in terminal
 * @param cmdStr Command to be executed.
 */
public static void doCommand(String cmdStr) {
    try {
        // Define the command
        ProcessBuilder builder = new ProcessBuilder("bash", "-c", cmdStr); // Example command: list files
        builder.redirectErrorStream(true);
        //1111111//1111111//1111111//1111111//1111111//1111111//1111111//1111111//1111111//1111111        
        // Start the process
        Process process = builder.start();
        InputStreamReader isRead;
        isRead =  new InputStreamReader(process.getInputStream());
        // Capture the output
        BufferedReader reader = new BufferedReader(isRead);
        String line;
        System.out.println(cmdStr);
        while ((line = reader.readLine()) != null) {
            System.out.println(line);
        }
        // Wait for the process to complete
        int exitCode = process.waitFor();
        System.out.println("Exited with code: " + exitCode);
        if (exitCode != 0) {
            throw new RuntimeException("Command failed: " + String.join(" ", cmdStr));
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
}





}


import java.io.File;
import java.io.IOException;
import java.util.Scanner; 
/**
 * Sales analysisDemo is like the hotel registrar that asks the user everything and refers it back to the system, in this case,
 * it refers the data to the Sales Analysis class.
 *
 * @author Rowan Cutler
 * @version 1.0
 * 
 * NOTICE: AI USAGE
 */



public class SalesAnalysisDemo
{
    public static void main(String[] args) throws IOException{
        String roneyFile;
        Scanner input = new Scanner(System.in); 
        System.out.println("What if your file path bro?");
        roneyFile = input.nextLine();
        
        while (! new File (roneyFile).exists()) {
            System.out.println("File not found, please re-enter");
            roneyFile = input.nextLine();
        }
        
        SalesAnalysis sa = new SalesAnalysis(roneyFile); 
             
        sa.processFile();
        sa.writeOutput();
        
        input.close();
    }
}

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner; 
import java.text.DecimalFormat; 
import java.io.IOException;



/**
 * Received the driver data and calculates it accordingly
 *
 * @author Rowan Cutler
 * @version 1.0
 *
 *
 * NOTICE: AI USAGE
 */





public class SalesAnalysis
{
    double [] WeeklyNumber;
    String inputFile;
    public static final int WEEKS_IN_MONTH = 4;
    
 private int currentWeekIndex = 0; 
    
     public SalesAnalysis(String fileName) {
        this.inputFile = fileName;
        this.WeeklyNumber = new double[WEEKS_IN_MONTH]; 
    }
    
    public void processFile() {
        File file = new File(inputFile);
        Scanner scanner = null;
        
        try {
            scanner = new Scanner(file); 
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] salesArray = line.split(","); 
                setArrayElement(salesArray);
            }
        } catch (FileNotFoundException e) {
            System.err.println("Error: The file " + inputFile + " was not found. " + e.getMessage());
        } catch (NumberFormatException e) {
            System.err.println("Error processing numeric data in the file: " + e.getMessage());
        } finally {
            if (scanner != null) {
                scanner.close();
            }
        }
    }
    
    private void setArrayElement(String[] inArray) {
        double weeklyTotal = 0;
        for (String dailySaleString : inArray) {
            weeklyTotal += Double.parseDouble(dailySaleString); 
        }
        
        if (currentWeekIndex < WEEKS_IN_MONTH) {
            WeeklyNumber[currentWeekIndex] = weeklyTotal;
            currentWeekIndex++;
        }
    }
    
    public void writeOutput() {
        double totalSalesForAllWeeks = 0;
        double minSales = Double.MAX_VALUE;
        double maxSales = Double.MIN_VALUE;
        int minWeekIndex = -1;
        int maxWeekIndex = -1;
        
        System.out.println();

        for (int i = 0; i < WeeklyNumber.length; i++) {
            double currentWeekSales = WeeklyNumber[i];
            totalSalesForAllWeeks += currentWeekSales;
            double avgDailySales = currentWeekSales / 7.0;

            System.out.printf("Week%d Info%n", i + 1);
            System.out.printf("Total Sales: $%,.2f%n", currentWeekSales);
            System.out.printf("Avg Daily Sales for Week: $%,.2f%n", avgDailySales);
            
            if (currentWeekSales < minSales) {
                minSales = currentWeekSales;
                minWeekIndex = i + 1;
            }
            if (currentWeekSales > maxSales) {
                maxSales = currentWeekSales;
                maxWeekIndex = i + 1;
            }
        }
        
        double avgWeeklySales = totalSalesForAllWeeks / WEEKS_IN_MONTH;
        
        System.out.printf("Total Sales for all Weeks: $%,.2f%n", totalSalesForAllWeeks);
        System.out.printf("Avg Weekly Sales: $%,.2f%n", avgWeeklySales);
        System.out.printf("Week%d had the highest amount of sales%n", maxWeekIndex);
        System.out.printf("Week%d had the lowest amount of sales%n", minWeekIndex);
    }
}

import java.io.*;
import java.util.*;
public class Statistics
{
    Statistics[] allStats = new Statistics[100];
    Record rec = new Record();
    Archer ar = new Archer();
    Scanner inputScanner = new Scanner(System.in);
    
    int totalRecords = 0;
    String roundName = "";
    int roundScore = 0;
    int roundGolds;
    int roundHits;
    
    /**
     * statistics data is added to a temporary array to be later written to file and processed
     */
    public void addStatsToArray(Statistics tempStats)
    {
        allStats[totalRecords] = tempStats;
        totalRecords++;
    }
    
    /**
     * file reader runs until it finds a blank space in the file which indicates it to stop
     * all data is split using the commas in the file and added to the table in the search sort panel
     * the process is wrapped in a try-catch block due to the possibility of errors
     */
    public void readScoresFromFile()
    {
        allStats = new Statistics[100];
        String tempString = "";
        
        try
        {
            FileReader fr = new FileReader(ar.activeUserAgbNum + ".txt");
            BufferedReader br = new BufferedReader(fr);
            tempString = br.readLine();
            
            while (tempString!=null)
            {
                System.out.println(tempString);
                String[] splitData = tempString.split(",");
                Statistics tempStats = new Statistics();
                
                tempStats.roundName = splitData[0];
                
                String tempScore = splitData[1];
                tempStats.roundScore = Integer.parseInt(tempScore);
                
                String tempGolds = splitData[2];
                tempStats.roundGolds = Integer.parseInt(tempGolds);
                
                String tempHits = splitData[3];
                tempStats.roundHits = Integer.parseInt(tempHits);
                
                addStatsToArray(tempStats);
                tempString = br.readLine();
            }
            br.close();
        }
        catch (Exception exc)
        {
            System.out.println("Reading Error");
            exc.printStackTrace();
        }
    }
    
    /**
     * buffered writer has been used so the file can be ammended instead of overwritten
     * each set of song details are written to a new line
     * stack trace is displayed if an error occurs
     */
    public void writeScoresToFile()
    {
        try
        {
            FileWriter fw = new FileWriter(ar.activeUserAgbNum + ".txt",true);
            BufferedWriter bw = new BufferedWriter(fw);
            for (int i=0; i<totalRecords; i++)
            {
                Statistics tempStats = allStats[i];
                bw.write(tempStats.toString());
                bw.write("\r\n");
            }
            bw.close();
        }
        catch (Exception exc)
        {
            System.out.println("Writing Error");
            exc.printStackTrace();
        }
    }
    
    /**
     * insertion sort used to order statistics by round name aplhabetically
     */
    public void sortClubRecordsByRound()
    {
        int outerCount;
        int innerCount;
        for (outerCount = 1; outerCount<totalRecords; outerCount++)
        {
            Statistics activeItem = allStats[outerCount];
            innerCount = outerCount - 1;
            while ( innerCount>=0 && allStats[innerCount].roundName.equals(activeItem.roundName)==false)
            {
                allStats[innerCount+1] = allStats[innerCount];
                innerCount = innerCount - 1;
            }
            allStats[innerCount+1] = activeItem;
        }
    }
    
    /**
     * insertion sort is used to order the display table for statistics by score in descending order
     */
    public void sortClubRecordsByScore()
    {
        boolean sortComplete = false;
        boolean swapped = false;
        int numOfSwaps = 0;
        
        while (sortComplete = false)
        {
            for (int outerLoop = 0; outerLoop < totalRecords; outerLoop++)
            {
                swapped = false;
                for (int innerLoop = 0; innerLoop < (totalRecords -1); innerLoop++)
                {
                    Statistics tempStats = allStats[innerLoop];
                    Statistics tempStatsTwo = allStats[innerLoop + 1];
                    double tempStatScore = tempStats.roundScore;
                    double tempStatScoreTwo = tempStatsTwo.roundScore;
                    Statistics tempStatThree;
                    
                    if (Double.compare(tempStatScore, tempStatScoreTwo) > 0)
                    {
                        tempStatThree = allStats[innerLoop];
                        allStats[innerLoop] = allStats[innerLoop +1];
                        allStats[innerLoop + 1] = tempStatThree;
                        swapped = true;
                    }
                }
                if (numOfSwaps == 0)
                {
                    sortComplete = true;
                }
            }
        }
    }
    
    /**
     * insertion sort is used to order the display table for statistics by the number of golds in descending order
     */
    public void sortClubRecordsByGolds()
    {
        boolean sortComplete = false;
        boolean swapped = false;
        int numOfSwaps = 0;
        
        while (sortComplete = false)
        {
            for (int outerLoop = 0; outerLoop < totalRecords; outerLoop++)
            {
                swapped = false;
                for (int innerLoop = 0; innerLoop < (totalRecords -1); innerLoop++)
                {
                    Statistics tempStats = allStats[innerLoop];
                    Statistics tempStatsTwo = allStats[innerLoop + 1];
                    double tempStatGolds = tempStats.roundGolds;
                    double tempStatGoldsTwo = tempStatsTwo.roundGolds;
                    Statistics tempStatThree;
                    
                    if (Double.compare(tempStatGolds, tempStatGoldsTwo) > 0)
                    {
                        tempStatThree = allStats[innerLoop];
                        allStats[innerLoop] = allStats[innerLoop +1];
                        allStats[innerLoop + 1] = tempStatThree;
                        swapped = true;
                    }
                }
                if (numOfSwaps == 0)
                {
                    sortComplete = true;
                }
            }
        }
    }
}

import java.util.*;
import java.io.*;
public class Record
{
    ArcherList arList = new ArcherList();
    Record[] recordList = new Record[100];
    Scanner inputScanner = new Scanner(System.in);
    
    String recordRoundName = "";
    String searchRecord = "";
    int distance = -1;
    String distanceUnit = "";
    int totalRecords = 0;
    int recordScore = -1;
    int newRecordScore = -1;
    int tempListLocation = -1;
    String season = "";
    String bowStyle = "";
    
    /**
     * used to store the newest inputted data to the records array for processing
     */
    public void addToArray(Record tempRecord)
    {
        recordList[totalRecords] = tempRecord;
        totalRecords++;
    }
    
    /**
     * The method uses an insertion sort to re-order the record data aplhabetically by round name 
     */
    public void sortClubRecordsByRound()
    {
        int outerCount;
        int innerCount;
        for (outerCount = 1; outerCount<totalRecords; outerCount++)
        {
            Record activeItem = recordList[outerCount];
            innerCount = outerCount - 1;
            while ( innerCount>=0 && recordList[innerCount].recordRoundName.equals(activeItem.recordRoundName)==false)
            {
                recordList[innerCount+1] = recordList[innerCount];
                innerCount = innerCount - 1;
            }
            recordList[innerCount+1] = activeItem;
        }
    }
    
    /**
     * The method uses an insertion sort to re-order the record data by score in descending order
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
                    Record tempRecord = recordList[innerLoop];
                    Record tempRecordTwo = recordList[innerLoop + 1];
                    double tempRecordScore = tempRecord.recordScore;
                    double tempRecordScoreTwo = tempRecordTwo.recordScore;
                    Record tempRecordThree;
                    
                    if (Double.compare(tempRecordScore, tempRecordScoreTwo) > 0)
                    {
                        tempRecordThree = recordList[innerLoop];
                        recordList[innerLoop] = recordList[innerLoop +1];
                        recordList[innerLoop + 1] = tempRecordThree;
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
     * Insertion sort is used to sort the data by the season - grouping outdoor & indoor rounds together respectively
     */
    public void sortClubRecordsBySeason()
    {
        int outerCount;
        int innerCount;
        for (outerCount = 1; outerCount<totalRecords; outerCount++)
        {
            Record activeItem = recordList[outerCount];
            innerCount = outerCount - 1;
            while ( innerCount>=0 && recordList[innerCount].season.equals(activeItem.season)==false)
            {
                recordList[innerCount+1] = recordList[innerCount];
                innerCount = innerCount - 1;
            }
            recordList[innerCount+1] = activeItem;
        }    
    }
    
    /**
     * file reader runs until it finds a blank space in the file which indicates it to stop
     * all data is split using the commas in the file and added to the table in the search sort panel
     * the process is wrapped in a try-catch block due to the possibility of errors
     */
    public void readRecordsFromFile()
    {
        recordList = new Record[100];
        String tempString = "";
        
        try
        {
            FileReader fr = new FileReader("RecordList.txt");
            BufferedReader br = new BufferedReader(fr);
            tempString = br.readLine();
            
            while (tempString!=null)
            {
                System.out.println(tempString);
                String[] splitData = tempString.split(",");
                Record tempRecord = new Record();
                
                tempRecord.recordRoundName = splitData[0];
                
                String tempStringScore = splitData[1];
                int tempStringScoreTwo = Integer.parseInt(tempStringScore);
                tempRecord.recordScore = tempStringScoreTwo;
                
                String tempStringDistance = splitData[2];
                int tempStringDistanceTwo = Integer.parseInt(tempStringDistance);
                tempRecord.distance = tempStringDistanceTwo;
                
                tempRecord.distanceUnit = splitData[3];
                tempRecord.bowStyle = splitData[4];
                tempRecord.season = splitData[5];
                
                addToArray(tempRecord);
                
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
    public void writeRecordsToFile()
    {
        try
        {
            FileWriter fw = new FileWriter("RecordList.txt", true);
            BufferedWriter bw = new BufferedWriter(fw);
            for (int i=0; i<totalRecords; i++)
            {
                Record tempRecord = recordList[i];
                bw.write(tempRecord.toString());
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
}

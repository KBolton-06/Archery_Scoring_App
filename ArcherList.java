import java.io.*;
import java.util.Scanner;

public class ArcherList
{
    Archer ar = new Archer();
    Archer[] allArchers = new Archer[100];
    ArcherList[] tempArcher = new ArcherList[8];
    String[] tempAR = new String[8];
    int totalRecords = 0;
    int arrayPosition = -1;
    
    /**
     * adds data to thearcher array for processing and storage
     */
    public void addToArray(Archer tempArcher)
    {
        
        tempArcher.forename = ar.forename;
        tempArcher.surname = ar.surname;
        tempArcher.agbNum = ar.agbNum;
        tempArcher.ageCategory = ar.ageCategory;
        tempArcher.dob = ar.dob;
        tempArcher.bowStyle = ar.bowStyle;
        tempArcher.gender = ar.gender;
        tempArcher.username = ar.username;
        tempArcher.password = ar.password;
        allArchers[totalRecords] = tempArcher;
        totalRecords++;
    }
        
    /**
     * used in order to remove visibility of arcger profiles that are no longer active
     */
    public void archiveArcher()
    {
        readArchersFromFile();
        searchByAgbNum();
        int i = 0;
        allArchers[i].markAsArchived = true;
    }
    
    /**
     * buffered writer has been used so the file can be ammended instead of overwritten
     * each set of song details are written to a new line
     * stack trace is displayed if an error occurs
     */
    public void writeArchersToFile()
    {
        try
        {
            FileWriter fw = new FileWriter("ArcherList.txt", true);
            BufferedWriter bw = new BufferedWriter(fw);
            for (int i = 0; i<8/*totalRecords*/; i++)
            {
                Archer tempAr = allArchers[i];
                //bw.write(tempAR.toString());
                bw.write(tempAr+"");
                //bw.write(ar.archerDetails);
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
     * file reader runs until it finds a blank space in the file which indicates it to stop
     * all data is split using the commas in the file and added to the table in the search sort panel
     * the process is wrapped in a try-catch block due to the possibility of errors
     */
    public void readArchersFromFile()
    {
        allArchers = new Archer[100];
        String tempString = "";
        
        try
        {
            FileReader fr = new FileReader("ArcherList.txt");
            BufferedReader br = new BufferedReader(fr);
            tempString = br.readLine();
            
            while (tempString != null)
            {
                System.out.println(tempString);
                String[] splitData = tempString.split(",");
                Archer tempAR = new Archer();
                tempAR.forename = splitData[0];
                tempAR.surname = splitData[1];
                tempAR.agbNum = splitData[2];
                tempAR.ageCategory = splitData[3];
                tempAR.dob = splitData[4];
                tempAR.bowStyle = splitData[5];
                tempAR.gender = splitData[6];
                tempAR.username = splitData[7];
                tempAR.password = splitData[8];
                /*
                String tempMarkArchived = splitData[7];
                if (tempMarkArchived.equals("true"))
                {
                    tempAR.markAsArchived = true;
                }
                else if (tempMarkArchived.equals("false"))
                {
                    tempAR.markAsArchived = false;
                }*/
                addToArray(tempAR);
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
     * insertion sort is used to locate the archer profile to be archived
     */
    public void searchByAgbNum()
    {
        Scanner inputScanner = new Scanner(System.in);
        Archer[] tempArcherArray = new Archer[100];
        int tempPosition = 0;
        System.out.println("AGB num to archive");
        String searchAgbNum = inputScanner.nextLine();
        for (int i=0; i<totalRecords; i++)
        {
            Archer tempAR = allArchers[i];
            String tempArcher = tempAR.agbNum;
            if (allArchers[i].agbNum.equals(searchAgbNum))
            {
                tempArcherArray[tempPosition] = allArchers[i];
                tempPosition++;
            }
        }    
    }
    
    /**
     * insertion sort used to order alphabetically by forname
     */
    public void sortByForename()
    {
        int outerCount;
        int innerCount;
        for (outerCount = 1; outerCount<totalRecords; outerCount++)
        {
            Archer currentItem = allArchers[outerCount];
            innerCount = outerCount - 1;
            while ( innerCount>=0 && allArchers[innerCount].forename.equals(currentItem.forename)==false)
            {
                allArchers[innerCount+1] = allArchers[innerCount];
                innerCount = innerCount - 1;
            }
            allArchers[innerCount+1] = currentItem;
        }
    }
    
    /**
     * insertion sort used to order alphabetically by surname
     */
    public void sortBySurname()
    {
        String currentItem;
        int outerCount;
        int innerCount;
        for (outerCount=1; outerCount<totalRecords; outerCount++)
        {
            currentItem = allArchers[outerCount].surname;
            innerCount = outerCount - 1;
            while (innerCount>=0 && allArchers[innerCount].surname.equals(currentItem)==false)
            {
                allArchers[innerCount+1].surname = allArchers[innerCount].surname;
                innerCount = innerCount -1;
            }
            allArchers[innerCount+1].surname = currentItem;
        }
    }
    
    /**
     * bubble sort is used to sort the archer profiles by descending archery gb number
     */
    public void sortByAgbNum()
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
                    Archer tempArcher = allArchers[innerLoop];
                    Archer tempArcherTwo = allArchers[innerLoop + 1];
                    double tempAgbNum = Double.parseDouble(tempArcher.agbNum);
                    double tempAgbNumTwo = Double.parseDouble(tempArcherTwo.agbNum);
                    Archer tempArcherThree;
                    
                    if (Double.compare(tempAgbNum, tempAgbNumTwo) > 0)
                    {
                        tempArcherThree = allArchers[innerLoop];
                        allArchers[innerLoop] = allArchers[innerLoop +1];
                        allArchers[innerLoop + 1] = tempArcherThree;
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

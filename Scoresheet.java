
public class Scoresheet
{
    int arrowValue = 0;
    int roundLength = -1;
    double averageArrowValDbl = 0.00;
    String averageArrowVal;
    int numOfArrows = 0;
    int dozen = 1;
    int endNum = 0;
    int[] end = new int[6];
    int notFirstArrow = 0;
    
    int endTotal = 0;
    int dozenTotal = 0;
    int dozenHits = 0;
    int dozenGolds = 0;
    int runningTotal = 0;
    int finalTotal = 0;
    
    int golds = 0;
    int hits = 0;
    
    /**
     * this method is used whenever an arrow value button is clicked to add the value to the system
     * the system orders the list of values correctly and increments the end, dozen and running totals 
     * as well as the number of golds and average arrow value
     */
    public void scoreArrow(int arrowValue)
    {
        boolean complete = false;
        if (notFirstArrow > 0)
        {
            while (complete == false)        
            {   
                for (int i = notFirstArrow - 1; i>=0; i--)
                {
                    if (arrowValue > end[i])
                    {
                        end[i+1] = end[i];
                        if (i == 0)
                        {
                            end[0] = arrowValue;
                        }
                    }
                    else
                    {
                        end[i+1] = arrowValue;
                        complete = true;
                    }
                }
            }
        }
        else
        {
            end[0] = arrowValue;
        }
        
        if (arrowValue == 11)
        {
            arrowValue = 10;    
        }
        
        if (arrowValue > 0)
        {
            dozenHits++;
        }
        
        if (arrowValue == 11 || arrowValue == 10 || arrowValue == 9)
        {
            dozenGolds++;
        }
        
        endTotal = endTotal + arrowValue;
        dozenTotal = dozenTotal + arrowValue;
        runningTotal = runningTotal + arrowValue;
        numOfArrows++;
        notFirstArrow = notFirstArrow + 1;
        finalTotal = finalTotal + arrowValue;
        
        averageArrowValDbl = runningTotal/numOfArrows;
    }
    
    /**
     * this resets the previous ends first arrow value and total so the re-ordering of entered arrow values can be completed 
     */
    public void scoreEnd()
    {
        System.out.println("Scoring End");
        
        int[] end = new int[6];
        notFirstArrow = 0;
        
        endTotal = 0;
        endNum = endNum + 1;
    }
    
    /**
     * this method is called at the start of a dozen to reset the golds and hits values for the current dozen
     */
    public void scoreDozen()
    {
        System.out.println("Scoring Dozen");
        
        endNum = 0;
        
        golds = golds + dozenGolds;
        hits = hits + dozenHits;
        
        dozenTotal = 0;
        dozenHits = 0;
        dozenGolds = 0;
        
        dozen = dozen + 1;
    }
}

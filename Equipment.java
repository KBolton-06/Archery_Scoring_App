import java.util.*;
import java.io.*;
public class Equipment
{
    Equipment[] eqList = new Equipment[100];
    int totalRecords = 0;    
    String bowStyle = "";
    String bowModel = "";
    double bowPoundage = 0.00;
    String releaseAidType = "";
    String arrowModel = "";
    
    /**
     * used to store the newest inputted data to an equipment array for processing
     */
    public void addToArray(Equipment tempEqSet)
    {
        eqList[totalRecords] = tempEqSet;
        totalRecords++;
    }
}

import java.util.*;
import java.io.*;

public class Archer
{
    boolean markAsArchived = false;
    boolean markAsDeleted = false;
    String forename = "";
    String surname = "";
    String agbNum = "";
    String ageCategory = "";
    String dob = "";
    String bowStyle = "";
    String gender = "";
    String username = "";
    String password = "";
    String activeUserAgbNum = "3002316";
    int totalRecords = 1;
    Archer[] allArchers = new Archer[100];
    String archerDetails = "";
    
    /**
     * used to return a concatenated string value for the user inputted data fields
     */
    public String toString()
    {
        String archerData = forename+","+surname+","+agbNum+","+ageCategory+","+dob+","+bowStyle+","+gender;
        return archerData;
    }
    
    /**
     *method is used to quickly concatenate the entered values 
     */
    public void addDetails()
    {
        archerDetails = forename+","+surname+","+agbNum+","+ageCategory+","+dob+","+bowStyle+","+gender+","+username+","+password;    
    }
}

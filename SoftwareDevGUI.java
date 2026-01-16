import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.table.*;
import java.io.*;
import java.util.Arrays;
import java.util.Random;

public class SoftwareDevGUI
{
    JFrame softwareDevWindow = new JFrame();
    /**
     * Object Declarations
     */
    ArcherList arList = new ArcherList();
    Archer ar = new Archer();
    Equipment eq = new Equipment();
    Record rec = new Record();
    Scoresheet sc = new Scoresheet();
    Statistics stat = new Statistics();
    //**
    String searchArcher = "";
    //**
    JTabbedPane theTabs = new JTabbedPane();
    //**
    JLabel lblLogo = new JLabel();
    //**
    /**
     * Colour Declarations used for buttons & text throughout the system
     */
    Color yellow = new Color(255,226,7,255);
    Color purple = new Color(142,66,152,255);
    Color white = new Color(255,255,255,255);
    Color black = new Color(0,0,0,255);
    Color red = new Color(252,18,18);
    Color blue = new Color(16,98,230);
    Color green = new Color(30,181,0);
    //**
    /**
     * Login Panel declarations
     */
    JPanel loginPanel = new JPanel(null);
    
    JLabel lblUsername = new JLabel();
    JTextField tfUsername = new JTextField();
    JLabel lblPassword = new JLabel();
    JPasswordField pwfPassword = new JPasswordField();
    JButton btnLogin = new JButton();
    JButton btnAdminLogin = new JButton();
    JLabel loginIcon = new JLabel();
    JButton lgArcherNav = new JButton();
    //**
    /**
     * Demo Login Details
     */
    String currentUsername = "boltonk_06";
    String currentPassword = "Fg665241";
    
    String AdminUsername = "admin-wardS_79";
    String AdminPassword = "sec-2023";
    //**
    /**
     * Archer Panel declarations
     */
    JPanel newArcherPanel = new JPanel(null);
    DefaultListModel<String> archerModel = new DefaultListModel<>();
    JList<String> listArchers = new JList<>(archerModel);
    
    JButton btnAddNewArcher = new JButton();
    JButton btnWriteToFile = new JButton();
    JButton btnArcherLogout = new JButton();
    JLabel archerIcon = new JLabel();
    JLabel lblForename = new JLabel();
    JLabel lblSurname = new JLabel();
    JLabel lblAgbNum = new JLabel();
    JLabel lblAgeCategory = new JLabel();
    JLabel lblDob = new JLabel();
    JLabel lblBowStyle = new JLabel();
    JLabel lblGender = new JLabel();
    JTextField tfForename = new JTextField();
    JTextField tfSurname = new JTextField();
    JTextField tfAgbNum = new JTextField();
    JTextField tfAgeCategory = new JTextField();
    JTextField tfDob = new JTextField();
    JTextField tfBowStyle = new JTextField();
    JTextField tfGender = new JTextField();
    //**
    JLabel eqIcon = new JLabel();
    JLabel recIcon = new JLabel();
    JLabel createSSIcon = new JLabel();
    //**
    /**
     * Welcome Panel
     */
    JPanel welcomePanel = new JPanel(null);
    
    JLabel welcomeMessage = new JLabel();
    JLabel welcomeIcon = new JLabel();
    
    JButton btnEquipmentNav = new JButton();
    JButton btnRecordsNav = new JButton();
    JButton btnSSRecordsNav = new JButton();
    JButton btnCreateSSNav = new JButton();
    JButton btnStatsNav = new JButton();
    JButton btnLogout = new JButton();
    //**
    /**
     * Admin Welcome Panel
     */
    JPanel adminWelcomePanel = new JPanel(null);
    
    JLabel adminWelcomeMessage = new JLabel();
    JLabel adminWelcomeIcon = new JLabel();
    
    JButton btnAdEquipmentNav = new JButton();
    JButton btnAdRecordsNav = new JButton();
    JButton btnAdSSRecordsNav = new JButton();
    JButton btnAdCreateSSNav = new JButton();
    JButton btnAdStatsNav = new JButton();
    JButton btnSSArchersNav = new JButton();
    JButton btnAdLogout = new JButton();
    //**
    /**
     * Equipment Page
     */
    JPanel equipmentPanel = new JPanel(null);
    
    JButton btnEqWelcomeNav = new JButton();
    JLabel lblEqBowStyle = new JLabel();
    JTextField tfEqBowStyle = new JTextField();
    JLabel lblBowModelName = new JLabel();
    JTextField tfBowModelName = new JTextField();
    JLabel lblBowPoundage = new JLabel();
    JTextField tfBowPoundage = new JTextField();
    JLabel lblArrowModelName = new JLabel();
    JTextField tfArrowModelName = new JTextField();
    JLabel lblReleaseAidType = new JLabel();
    String[] releaseAidTypes = {"-Not Compound-","Trigger","Back-Tension","Hinge","Wrist"};
    JComboBox<String> cbxReleaseAidType = new JComboBox<>(releaseAidTypes);
    
    
    JButton btnAddEquipmentSet = new JButton();
    
    /**
     * Record Page Declarations
     */
    JPanel recordsPanel = new JPanel(null);
    
    JLabel lblRecordRoundName = new JLabel();
    JTextField tfRecordRoundName = new JTextField();
    
    JLabel lblRecordScore = new JLabel();
    JTextField tfRecordScore = new JTextField();
    
    JLabel lblDistance = new JLabel();
    JTextField tfDistance = new JTextField();
    
    JLabel lblDistanceUnit = new JLabel();
    String[] DistanceUnits = {"-None-","Yards","Metres"};
    JComboBox<String> cbxDistanceUnits = new JComboBox<>(DistanceUnits);
    
    JLabel lblSeason = new JLabel();
    String[] seasonOptions = {"-None-","Outdoor","Indoor"};
    JComboBox<String> cbxSeason = new JComboBox<>(seasonOptions);
    
    JButton btnAddClubRecord = new JButton();
    JButton btnRefreshRecordTable = new JButton();
    JButton btnClearRecordTable = new JButton();
    JButton btnRecWelcomeNav = new JButton();
    
    /**
     * Search/Sort Records Panel
     */
    JPanel searchSortRecordsPanel = new JPanel(null);
    
    JButton btnSSRecWelcomeNav = new JButton();
    JButton btnRefreshRecordsTable = new JButton();
    
    JLabel lblRecordSearchType = new JLabel();
    String[] RecordSearchTypes = {"Round Name","Score","Bow Style"};
    JComboBox<String> cbxRecordSearchType = new JComboBox<>(RecordSearchTypes);
    JLabel lblSearchRecord = new JLabel();
    JButton btnSearchRecord = new JButton();
    
    JLabel lblRecordSortType = new JLabel();
    String[] RecordSortTypes = {"Round","Score","Season"};
    JComboBox<String> cbxRecordSortType = new JComboBox<>(RecordSortTypes);
    JLabel lblSortRecords = new JLabel();
    JButton btnSortRecords = new JButton();
    
    String[] recordHeadings = {"Round","Record Score","Distance","Distance Unit","Bow Style","Season"};
    DefaultTableModel recordModel = new DefaultTableModel(recordHeadings,0);
    JTable recordTable = new JTable(recordModel);
    JScrollPane recordTableScroll = new JScrollPane(recordTable);
    
    //**
    /**
     * Create Scoresheet Panel declarations
     */
    JPanel createSSPanel = new JPanel();
    
    String[][] roundList = {{"-None-","York","Hereford","Bristol I-V","St George","Albion","Windsor",
        "Western","National","Warick","American","St Nicholas","Metric I-V","WA 1440","WA 720","Frostbite","WA 18m","WA 25m",
        "Stafford","Vegas","Bray I","Bray II","Portsmouth","Worcester"},{"--","12","12","12","9","9","9","8","6",
            "4","7.5","7","12","12","6","3","5","5","6","5","3","3","5","6"}};
    
    JButton btnCreateScoresheet = new JButton();
    String[] cbxRoundData = {};
    JComboBox<String> cbxRound = new JComboBox<>(roundList[0]);
    JButton btnMarkSSComplete = new JButton();
    JButton btnCSWelcomeNav = new JButton();
    JButton btnAddDozen = new JButton();
    
    //**
    /**
     * Scoresheet Panel Declarations
     */
    JPanel scoresheetPanel = new JPanel(null);
    
    JLabel lblSSRoundName = new JLabel();
    JLabel lblCurrentAverage = new JLabel();
    JLabel lblCurrentAverageVal = new JLabel();
    JLabel lblFinalTotal = new JLabel();
    JLabel lblFinalTotalVal = new JLabel();
    
    JButton btnX = new JButton();
    JButton btn10 = new JButton();
    JButton btn9 = new JButton();
    JButton btn8 = new JButton();
    JButton btn7 = new JButton();
    JButton btn6 = new JButton();
    JButton btn5 = new JButton();
    JButton btn4 = new JButton();
    JButton btn3 = new JButton();
    JButton btn2 = new JButton();
    JButton btn1 = new JButton();
    JButton btnM = new JButton();
    
    String[] scoresheetHeadings = new String[] {"","","","","","","","ET","","","","","","","ET","Hits","Golds","Doz","RT"};
    DefaultTableModel scoresheetModel = new DefaultTableModel(scoresheetHeadings,0);
    JTable scoresheetTable = new JTable(scoresheetModel);
    JScrollPane scoresheetTableScroll = new JScrollPane(scoresheetTable);
    //**
    /**
     * Statistics Panel declarations
     */
    JPanel statsPanel = new JPanel(null);
    
    JButton statsSearch = new JButton();
    JButton btnStatsWelcomeNav = new JButton();
    JButton btnRefreshStatsTable = new JButton();
    
    JLabel lblStatsSearchType = new JLabel();
    String[] StatsSearchTypes = {"Round Name","Score"};
    JComboBox<String> cbxStatsSearchType = new JComboBox<>(StatsSearchTypes);
    JLabel lblSearchStat = new JLabel();
    
    JLabel lblStatsSortType = new JLabel();
    String[] StatsSortTypes = {"Round","Score","Golds"};
    JComboBox<String> cbxStatsSortType = new JComboBox<>(StatsSortTypes);
    JLabel lblSortStats = new JLabel();
    JButton btnSortStats = new JButton();
    
    String[] StatsHeadings = {"Round","Score","Golds","Hits"};
    DefaultTableModel statsModel = new DefaultTableModel(StatsHeadings,0);
    JTable statsTable = new JTable(statsModel);
    JScrollPane statsTableScroll = new JScrollPane(statsTable);
    
    //**
    /**
     * Admin Declarations
     */
    JPanel adminPanel = new JPanel(null);
    
    JButton btnAdWelcomeNav = new JButton();
    JButton btnSortArchers = new JButton();
    JButton btnSearchArchers = new JButton();
    JButton btnRefreshAdminTable = new JButton();
    
    String[] cbxAdminSearchType_data = new String[] {"-None-","Forename","Surname","AGB Num"};
    JComboBox<String> cbxAdminSearchType = new JComboBox<String> (cbxAdminSearchType_data);
    
    String[] cbxAdminSortType_data = new String[] {"-None-","Forename","Surname","AGB Num"};
    JComboBox<String> cbxAdminSortType = new JComboBox<String> (cbxAdminSortType_data);
    
    String[] adminSSHeadings = {"Forename","Surname","AGB Num","Age Category","DOB","Bow Style","Gender"};
    DefaultTableModel adminSSModel = new DefaultTableModel(adminSSHeadings,0);
    JTable adminSSTable = new JTable(adminSSModel);
    JScrollPane adminSSTableScroll = new JScrollPane(adminSSTable);
    //**
    
    /**
     * declarations of the methods to initialise the panels and add the tabs to the system
     */
    public void initWindow()
    {
        softwareDevWindow.setLayout(new GridLayout(1,1));
        softwareDevWindow.setSize(900,750);
        softwareDevWindow.add(theTabs);       
        softwareDevWindow.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        /**
         * initialise panels
         */
        initLogin();
        initWelcome();
        initAdminWelcome();
        initNewArcher();
        initEquipment();
        initRecords();
        initSearchSortRecords();
        initCreateScoresheet();
        initScoresheet();
        initStats();
        initAdmin();
        
        theTabs.addTab("Login",loginPanel);
        theTabs.addTab("New Archer",newArcherPanel);
        theTabs.addTab("Welcome", welcomePanel);
        theTabs.addTab("Admin Welcome",adminWelcomePanel);
        theTabs.addTab("Equipment", equipmentPanel);
        theTabs.addTab("Records",recordsPanel);
        theTabs.addTab("Search/Sort Records",searchSortRecordsPanel);
        theTabs.addTab("Create Scoresheet",createSSPanel);
        theTabs.addTab("Scoresheet",scoresheetPanel);
        theTabs.addTab("Statistics",statsPanel);
        theTabs.addTab("Admin",adminPanel);
        /**
         * scalable for more tabs
         */
        theTabs.setSize(600,400);
        theTabs.setLocation(0,-50);
        
        softwareDevWindow.setVisible(true);
    }
    
    /**
     * initialisations for the login panel
     */
    public void initLogin()
    {
        lblUsername.setLocation(60,200);
        lblUsername.setSize(90,50);
        lblUsername.setOpaque(true);
        lblUsername.setText("Username");
        //# lblUsername.setBackground(customlblColour);
        lblUsername.setForeground(purple);
        loginPanel.add(lblUsername);
        
        tfUsername.setLocation(150,200);
        tfUsername.setSize(150,50);
        loginPanel.add(tfUsername);
        
        lblPassword.setLocation(60,300);
        lblPassword.setSize(90,50);
        lblPassword.setOpaque(true);
        lblPassword.setText("Password");
        //# lblPassword.setBackground(customlblColour);
        lblPassword.setForeground(purple);
        loginPanel.add(lblPassword);
        
        pwfPassword.setLocation(150,300);
        pwfPassword.setSize(150,50);
        loginPanel.add(pwfPassword);
        
        btnLogin.setLocation(100,400);
        btnLogin.setSize(150,50);
        btnLogin.addActionListener(e->btnLogin_Click());
        btnLogin.setText("Login");
        btnLogin.setBackground(yellow);
        btnLogin.setForeground(black);
        loginPanel.add(btnLogin);
        
        lgArcherNav.setLocation(300,400);
        lgArcherNav.setSize(150,50);
        lgArcherNav.setText("New Archer");
        lgArcherNav.setBackground(yellow);
        lgArcherNav.setForeground(black);
        lgArcherNav.addActionListener(e->lgArcherNav());
        loginPanel.add(lgArcherNav);
        
        btnAdminLogin.setLocation(100,500);
        btnAdminLogin.setSize(150,50);
        btnAdminLogin.addActionListener(e->btnAdminLogin_Click());
        btnAdminLogin.setText("Admin Login");
        btnAdminLogin.setBackground(yellow);
        btnAdminLogin.setForeground(black);
        loginPanel.add(btnAdminLogin);
        
        loginIcon.setLocation(400,0);
        loginIcon.setSize(250,250);
        loginIcon.setIcon( new ImageIcon("W&O_Logo.png") );
        loginIcon.setVisible(true);
        loginPanel.add(loginIcon);
    }
    
    /**
     * new archer panel initialisations
     */
    public void initNewArcher()
    {       
        archerIcon.setLocation(500,0);
        archerIcon.setSize(250,250);
        archerIcon.setIcon( new ImageIcon("W&O_Logo.png") );
        archerIcon.setVisible(true);
        newArcherPanel.add(archerIcon);
        
        lblForename.setLocation(100,0);
        lblForename.setSize(150,50);
        lblForename.setOpaque(true);
        lblForename.setText("Forename:");
        //# lblForename.setBackground(customlblColour);
        lblForename.setForeground(purple);
        newArcherPanel.add(lblForename);
        
        tfForename.setLocation(300,0);
        tfForename.setSize(100,50);
        newArcherPanel.add(tfForename);
        
        lblSurname.setLocation(100,50);
        lblSurname.setSize(150,50);
        lblSurname.setOpaque(true);
        lblSurname.setText("Surname:");
        //# lblSurname.setBackground(customlblColour);
        lblSurname.setForeground(purple);
        newArcherPanel.add(lblSurname);
        
        tfSurname.setLocation(300,50);
        tfSurname.setSize(100,50);
        newArcherPanel.add(tfSurname);
        
        lblAgbNum.setLocation(100,100);
        lblAgbNum.setSize(150,50);
        lblAgbNum.setOpaque(true);
        lblAgbNum.setText("ArcheryGB Number:");
        //# lblAgbNum.setBackground(customlblColour);
        lblAgbNum.setForeground(purple);
        newArcherPanel.add(lblAgbNum);
        
        tfAgbNum.setLocation(300,100);
        tfAgbNum.setSize(100,50);
        newArcherPanel.add(tfAgbNum);
        
        lblAgeCategory.setLocation(100,150);
        lblAgeCategory.setSize(150,50);
        lblAgeCategory.setOpaque(true);
        lblAgeCategory.setText("Age Category:");
        //# lblAgeCategory.setBackground(customlblColour);
        lblAgeCategory.setForeground(purple);
        newArcherPanel.add(lblAgeCategory);
        
        tfAgeCategory.setLocation(300,150);
        tfAgeCategory.setSize(100,50);
        newArcherPanel.add(tfAgeCategory);
        
        lblDob.setLocation(100,200);
        lblDob.setSize(150,50);
        lblDob.setOpaque(true);
        lblDob.setText("Date of Birth:");
        //# lblDob.setBackground(customlblColour);
        lblDob.setForeground(purple);
        newArcherPanel.add(lblDob);
        
        tfDob.setLocation(300,200);
        tfDob.setSize(100,50);
        newArcherPanel.add(tfDob);
        
        lblBowStyle.setLocation(100,250);
        lblBowStyle.setSize(100,50);
        lblBowStyle.setOpaque(true);
        lblBowStyle.setText("Bow Style:");
        //# lblBowStyle.setBackground(customlblColour);
        lblBowStyle.setForeground(purple);
        newArcherPanel.add(lblBowStyle);
        
        tfBowStyle.setLocation(300,250);
        tfBowStyle.setSize(100,50);
        newArcherPanel.add(tfBowStyle);
        
        lblGender.setLocation(100,300);
        lblGender.setSize(150,50);
        lblGender.setOpaque(true);
        lblGender.setText("Gender:");
        lblGender.setForeground(purple);
        newArcherPanel.add(lblGender);
        
        tfGender.setLocation(300,300);
        tfGender.setSize(100,50);
        newArcherPanel.add(tfGender);
        
        btnAddNewArcher.setLocation(250,450);
        btnAddNewArcher.setSize(150,50);
        btnAddNewArcher.setText("Add New Archer");
        btnAddNewArcher.setBackground(yellow);
        btnAddNewArcher.setForeground(black);
        btnAddNewArcher.addActionListener(e->addNewArcher());
        newArcherPanel.add(btnAddNewArcher);
        
        btnArcherLogout.setLocation(250,550);
        btnArcherLogout.setSize(150,50);
        btnArcherLogout.setText("Login Panel");
        btnArcherLogout.setBackground(yellow);
        btnArcherLogout.setForeground(black);
        btnArcherLogout.addActionListener(e->btnLogout_Click());
        newArcherPanel.add(btnArcherLogout);
    }
    
    /**
     * welcome panel initialisations
     */
    public void initWelcome()
    {
        welcomeMessage.setLocation(150,250);
        welcomeMessage.setSize(200,100);
        welcomeMessage.setText("Welcome to the system");
        welcomeMessage.setForeground(purple);
        welcomePanel.add(welcomeMessage);
        
        welcomeIcon.setLocation(600,150);
        welcomeIcon.setSize(250,250);
        welcomeIcon.setIcon( new ImageIcon("W&O_Logo.png") );
        welcomeIcon.setVisible(true);
        welcomePanel.add(welcomeIcon);
        
        btnEquipmentNav.setLocation(100,50);
        btnEquipmentNav.setSize(150,50);
        btnEquipmentNav.setText("Equipment Panel");
        btnEquipmentNav.addActionListener(e->equipmentNav());
        btnEquipmentNav.setBackground(yellow);
        welcomePanel.add(btnEquipmentNav);
        
        btnRecordsNav.setLocation(300,50);
        btnRecordsNav.setSize(150,50);
        btnRecordsNav.setText("Records Panel");
        btnRecordsNav.addActionListener(e->recordsNav());
        btnRecordsNav.setBackground(yellow);
        welcomePanel.add(btnRecordsNav);
        
        btnSSRecordsNav.setLocation(100,500);
        btnSSRecordsNav.setSize(155,50);
        btnSSRecordsNav.setText("Search/Sort Records");
        btnSSRecordsNav.addActionListener(e->recordSSNav());
        btnSSRecordsNav.setBackground(yellow);
        welcomePanel.add(btnSSRecordsNav);
        
        btnCreateSSNav.setLocation(300,500);
        btnCreateSSNav.setSize(150,50);
        btnCreateSSNav.setText("Create Scoresheet");
        btnCreateSSNav.addActionListener(e->createScoresheetNav());
        btnCreateSSNav.setBackground(yellow);
        welcomePanel.add(btnCreateSSNav);
        
        btnStatsNav.setLocation(500,500);
        btnStatsNav.setSize(150,50);
        btnStatsNav.setText("Statistics");
        btnStatsNav.addActionListener(e->statsNav());
        btnStatsNav.setBackground(yellow);
        welcomePanel.add(btnStatsNav);
        
        btnLogout.setLocation(700,500);
        btnLogout.setSize(150,50);
        btnLogout.setText("Logout");
        btnLogout.addActionListener(e->btnLogout_Click());
        btnLogout.setBackground(yellow);
        welcomePanel.add(btnLogout);
        
        btnSSArchersNav.setLocation(500,50);
        btnSSArchersNav.setSize(155,50);
        btnSSArchersNav.setText("Search/Sort Archers");
        btnSSArchersNav.addActionListener(e->adminNav());
        btnSSArchersNav.setBackground(yellow);
        welcomePanel.add(btnSSArchersNav);
    }
    
    /**
     * admin welcome panel initialisations
     */
    public void initAdminWelcome()
    {
        adminWelcomeMessage.setLocation(150,250);
        adminWelcomeMessage.setSize(200,100);
        adminWelcomeMessage.setText("Welcome to the system");
        adminWelcomeMessage.setForeground(purple);
        adminWelcomePanel.add(adminWelcomeMessage);
        
        adminWelcomeIcon.setLocation(600,150);
        adminWelcomeIcon.setSize(250,250);
        adminWelcomeIcon.setIcon( new ImageIcon("W&O_Logo.png") );
        adminWelcomeIcon.setVisible(true);
        adminWelcomePanel.add(adminWelcomeIcon);
        
        btnAdEquipmentNav.setLocation(100,50);
        btnAdEquipmentNav.setSize(150,50);
        btnAdEquipmentNav.setText("Equipment Panel");
        btnAdEquipmentNav.addActionListener(e->equipmentNav());
        btnAdEquipmentNav.setBackground(yellow);
        adminWelcomePanel.add(btnAdEquipmentNav);
        
        btnAdRecordsNav.setLocation(300,50);
        btnAdRecordsNav.setSize(150,50);
        btnAdRecordsNav.setText("Records Panel");
        btnAdRecordsNav.addActionListener(e->recordsNav());
        btnAdRecordsNav.setBackground(yellow);
        adminWelcomePanel.add(btnAdRecordsNav);
        
        btnAdSSRecordsNav.setLocation(500,50);
        btnAdSSRecordsNav.setSize(155,50);
        btnAdSSRecordsNav.setText("Search/Sort Records");
        btnAdSSRecordsNav.addActionListener(e->recordSSNav());
        btnAdSSRecordsNav.setBackground(yellow);
        adminWelcomePanel.add(btnAdSSRecordsNav);
        
        btnAdCreateSSNav.setLocation(300,500);
        btnAdCreateSSNav.setSize(150,50);
        btnAdCreateSSNav.setText("Create Scoresheet");
        btnAdCreateSSNav.addActionListener(e->createScoresheetNav());
        btnAdCreateSSNav.setBackground(yellow);
        adminWelcomePanel.add(btnAdCreateSSNav);
        
        btnAdStatsNav.setLocation(500,500);
        btnAdStatsNav.setSize(150,50);
        btnAdStatsNav.setText("Statistics");
        btnAdStatsNav.addActionListener(e->statsNav());
        btnAdStatsNav.setBackground(yellow);
        adminWelcomePanel.add(btnAdStatsNav);
        
        btnSSArchersNav.setLocation(100,500);
        btnSSArchersNav.setSize(155,50);
        btnSSArchersNav.setText("Search/Sort Archers");
        btnSSArchersNav.addActionListener(e->adminNav());
        btnSSArchersNav.setBackground(yellow);
        adminWelcomePanel.add(btnSSArchersNav);
        
        btnAdLogout.setLocation(700,500);
        btnAdLogout.setSize(150,50);
        btnAdLogout.setText("Logout");
        btnAdLogout.addActionListener(e->btnLogout_Click());
        btnAdLogout.setBackground(yellow);
        adminWelcomePanel.add(btnAdLogout);
    }
    
    /**
     * equipment panel initialisations
     */
    public void initEquipment()
    {
        eqIcon.setLocation(500,0);
        eqIcon.setSize(250,250);
        eqIcon.setIcon( new ImageIcon("W&O_Logo.png") );
        eqIcon.setVisible(true);
        equipmentPanel.add(eqIcon);
        
        lblEqBowStyle.setLocation(150,0);
        lblEqBowStyle.setSize(150,50);
        lblEqBowStyle.setText("Bow Style");
        //# lblEqBowStyle.setBackground(customlblColour);
        lblEqBowStyle.setForeground(purple);
        equipmentPanel.add(lblEqBowStyle);
        
        tfEqBowStyle.setLocation(250,0);
        tfEqBowStyle.setSize(150,50);
        equipmentPanel.add(tfEqBowStyle);
        
        lblBowModelName.setLocation(150,50);
        lblBowModelName.setSize(150,50);
        lblBowModelName.setText("Bow Model");
        //# lblBowModelName.setBackground(customlblColour);
        lblBowModelName.setForeground(purple);
        equipmentPanel.add(lblBowModelName);
        
        tfBowModelName.setLocation(250,50);
        tfBowModelName.setSize(150,50);
        equipmentPanel.add(tfBowModelName);
        
        lblBowPoundage.setLocation(150,100);
        lblBowPoundage.setSize(150,50);
        lblBowPoundage.setText("Bow Poundage");
        //# lblBowPoundage.setBackground(customlblColour);
        lblBowPoundage.setForeground(purple);
        equipmentPanel.add(lblBowPoundage);
        
        tfBowPoundage.setLocation(250,100);
        tfBowPoundage.setSize(150,50);
        equipmentPanel.add(tfBowPoundage);
             
        lblReleaseAidType.setLocation(150,150);
        lblReleaseAidType.setSize(150,50);
        lblReleaseAidType.setText("Release Aid Type");
        lblReleaseAidType.setForeground(purple);
        equipmentPanel.add(lblReleaseAidType);
        
        cbxReleaseAidType.setLocation(250,150);
        cbxReleaseAidType.setSize(150,50);
        cbxReleaseAidType.setEditable(false);
        cbxReleaseAidType.setBackground(white);
        equipmentPanel.add(cbxReleaseAidType);
        
        lblArrowModelName.setLocation(150,200);
        lblArrowModelName.setSize(150,50);
        lblArrowModelName.setText("Arrow Model");
        //# lblArrowModelName.setBackground(customlblColour);
        lblArrowModelName.setForeground(purple);
        equipmentPanel.add(lblArrowModelName);
        
        tfArrowModelName.setLocation(250,200);
        tfArrowModelName.setSize(150,50);
        equipmentPanel.add(tfArrowModelName);
                
        btnAddEquipmentSet.setLocation(150,300);
        btnAddEquipmentSet.setSize(150,50);
        btnAddEquipmentSet.setText("Add Equipment Set");
        btnAddEquipmentSet.addActionListener(e->btnAddEquipmentSet_Click());
        btnAddEquipmentSet.setBackground(yellow);
        btnAddEquipmentSet.setForeground(black);
        equipmentPanel.add(btnAddEquipmentSet);
        
        btnEqWelcomeNav.setLocation(350,300);
        btnEqWelcomeNav.setSize(150,50);
        btnEqWelcomeNav.setText("Welcome Panel");
        btnEqWelcomeNav.addActionListener(e->welcomeNav());
        btnEqWelcomeNav.setBackground(yellow);
        btnEqWelcomeNav.setForeground(black);
        equipmentPanel.add(btnEqWelcomeNav);
        
    }
    
    /**
     * records panel initialisations
     */
    public void initRecords()
    {
        recIcon.setLocation(500,0);
        recIcon.setSize(250,250);
        recIcon.setIcon( new ImageIcon("W&O_Logo.png") );
        recIcon.setVisible(true);
        recordsPanel.add(recIcon);
        
        lblRecordRoundName.setLocation(150,50);
        lblRecordRoundName.setSize(150,50);
        lblRecordRoundName.setText("Round Name:");
        lblRecordRoundName.setVisible(true);
        lblRecordRoundName.setForeground(purple);
        recordsPanel.add(lblRecordRoundName);
        
        tfRecordRoundName.setLocation(250,50);
        tfRecordRoundName.setSize(150,50);
        recordsPanel.add(tfRecordRoundName);
        
        lblRecordScore.setLocation(150,150);
        lblRecordScore.setSize(100,50);
        lblRecordScore.setText("Round Score:");
        lblRecordScore.setVisible(true);
        lblRecordScore.setForeground(purple);
        recordsPanel.add(lblRecordScore);
        
        tfRecordScore.setLocation(250,150);
        tfRecordScore.setSize(150,50);
        recordsPanel.add(tfRecordScore);
        
        lblDistance.setLocation(150,250);
        lblDistance.setSize(150,50);
        lblDistance.setText("Distance");
        lblDistance.setVisible(true);
        lblDistance.setForeground(purple);
        recordsPanel.add(lblDistance);
        
        tfDistance.setLocation(250,250);
        tfDistance.setSize(150,50);
        recordsPanel.add(tfDistance);
        
        lblDistanceUnit.setLocation(150,350);
        lblDistanceUnit.setSize(150,50);
        lblDistanceUnit.setText("Distance Unit");
        lblDistanceUnit.setVisible(true);
        lblDistanceUnit.setForeground(purple);
        recordsPanel.add(lblDistanceUnit);
        
        cbxDistanceUnits.setLocation(250,350);
        cbxDistanceUnits.setSize(150,50);
        cbxDistanceUnits.setEditable(false);
        cbxDistanceUnits.setBackground(white);
        recordsPanel.add(cbxDistanceUnits);
        
        lblSeason.setLocation(150,450);
        lblSeason.setSize(150,50);
        lblSeason.setText("Season");
        lblSeason.setVisible(true);
        lblSeason.setForeground(purple);
        recordsPanel.add(lblSeason);
        
        cbxSeason.setLocation(250,450);
        cbxSeason.setSize(150,50);
        cbxSeason.setEditable(false);
        cbxSeason.setBackground(white);
        recordsPanel.add(cbxSeason);
        
        btnAddClubRecord.setLocation(250,550);
        btnAddClubRecord.setSize(150,50);
        btnAddClubRecord.setText("Add Record");
        btnAddClubRecord.addActionListener(e->addClubRecord_Click());
        btnAddClubRecord.setBackground(yellow);
        btnAddClubRecord.setForeground(black);
        recordsPanel.add(btnAddClubRecord);
        
        btnRecWelcomeNav.setLocation(450,550);
        btnRecWelcomeNav.setSize(150,50);
        btnRecWelcomeNav.setText("Welcome Panel");
        btnRecWelcomeNav.addActionListener(e->welcomeNav());
        btnRecWelcomeNav.setBackground(yellow);
        btnRecWelcomeNav.setForeground(black);
        recordsPanel.add(btnRecWelcomeNav);
    }
    
    /**
     * search/sort records panel initialisations
     */
    public void initSearchSortRecords()
    {
        btnReadRecordsFromFile_Click();
        refreshRecordsTable();
        
        lblRecordSearchType.setLocation(50,400);
        lblRecordSearchType.setSize(150,50);
        lblRecordSearchType.setText("Search Type");
        //# lblRecordSearchType.setBackground(customLblColour);
        lblRecordSearchType.setForeground(purple);
        searchSortRecordsPanel.add(lblRecordSearchType);
        
        cbxRecordSearchType.setLocation(200,400);
        cbxRecordSearchType.setSize(150,50);
        cbxRecordSearchType.setEditable(false);
        cbxRecordSearchType.setBackground(white);
        cbxRecordSearchType.setForeground(black);
        searchSortRecordsPanel.add(cbxRecordSearchType);
        
        lblSearchRecord.setLocation(50,500);
        lblSearchRecord.setSize(150,50);
        lblSearchRecord.setText("Search Records");
        //# lblSearchRecord.setBackground(customLblColour);
        lblSearchRecord.setForeground(purple);
        searchSortRecordsPanel.add(lblSearchRecord);
        
        lblRecordSortType.setLocation(400,400);
        lblRecordSortType.setSize(150,50);
        lblRecordSortType.setText("Sort Type");
        lblRecordSortType.setForeground(purple);
        searchSortRecordsPanel.add(lblRecordSortType);
        
        cbxRecordSortType.setLocation(550,400);
        cbxRecordSortType.setSize(150,50);
        cbxRecordSortType.setEditable(false);
        cbxRecordSortType.setBackground(white);
        cbxRecordSortType.setForeground(black);
        searchSortRecordsPanel.add(cbxRecordSortType);
        
        btnSortRecords.setLocation(550,500);
        btnSortRecords.setSize(150,50);
        btnSortRecords.setText("Sort Records");
        btnSortRecords.addActionListener(e->sortClubRecords());
        btnSortRecords.setBackground(yellow);
        btnSortRecords.setForeground(black);
        searchSortRecordsPanel.add(btnSortRecords);
        
        btnSearchRecord.setLocation(200,500);
        btnSearchRecord.setSize(150,50);
        btnSearchRecord.setText("Search Records");
        btnSearchRecord.addActionListener(e->searchClubRecords());
        btnSearchRecord.setBackground(yellow);
        btnSearchRecord.setForeground(black);
        searchSortRecordsPanel.add(btnSearchRecord);
        
        btnRefreshRecordsTable.setLocation(200,600);
        btnRefreshRecordsTable.setSize(150,50);
        btnRefreshRecordsTable.setText("Refresh Table");
        btnRefreshRecordsTable.addActionListener(e->refreshRecordsTable());
        btnRefreshRecordsTable.setBackground(yellow);
        btnRefreshRecordsTable.setForeground(black);
        searchSortRecordsPanel.add(btnRefreshRecordsTable);
        
        btnSSRecWelcomeNav.setLocation(400,600);
        btnSSRecWelcomeNav.setSize(150,50);
        btnSSRecWelcomeNav.setText("Welcome Panel");
        btnSSRecWelcomeNav.addActionListener(e->welcomeNav());
        btnSSRecWelcomeNav.setBackground(yellow);
        btnSSRecWelcomeNav.setForeground(black);
        searchSortRecordsPanel.add(btnSSRecWelcomeNav);
        
        recordTableScroll.setLocation(30,30);
        recordTableScroll.setSize(700,350);
        searchSortRecordsPanel.add(recordTableScroll);
    }
    
    /**
     * scoresheet creation panel initialisations
     */
    public void initCreateScoresheet()
    {
        createSSIcon.setLocation(475,500);
        createSSIcon.setSize(250,250);
        createSSIcon.setIcon( new ImageIcon("W&O_Logo.png") );
        createSSIcon.setVisible(true);
        createSSPanel.add(createSSIcon);
        
        btnCreateScoresheet.setLocation(410,350);
        btnCreateScoresheet.setSize(150,50);
        btnCreateScoresheet.setText("Create Scoresheet");
        btnCreateScoresheet.addActionListener(e->createScoresheet());
        btnCreateScoresheet.setBackground(yellow);
        btnCreateScoresheet.setForeground(black);
        createSSPanel.add(btnCreateScoresheet);
        
        cbxRound.setLocation(475,211);
        cbxRound.setSize(150,50);
        cbxRound.setEditable(false);
        cbxRound.setBackground(purple);
        cbxRound.setForeground(white);
        createSSPanel.add(cbxRound);
        
        btnCSWelcomeNav.setLocation(450,600);
        btnCSWelcomeNav.setSize(150,50);
        btnCSWelcomeNav.setText("Welcome Panel");
        btnCSWelcomeNav.addActionListener(e->welcomeNav());
        btnCSWelcomeNav.setBackground(yellow);
        btnCSWelcomeNav.setForeground(black);
        createSSPanel.add(btnCSWelcomeNav);
    }
    
    /**
     * scoresheet panel initialisations
     */
    public void initScoresheet()
    {
        lblSSRoundName.setLocation(30,70);
        lblSSRoundName.setSize(150,50);
        lblSSRoundName.setText("Round Name");
        lblSSRoundName.setVisible(true);
        lblSSRoundName.setForeground(purple);
        scoresheetPanel.add(lblSSRoundName);
        
        lblCurrentAverage.setLocation(190,70);
        lblCurrentAverage.setSize(200,40);
        lblCurrentAverage.setText("Current Average Arrow Value");
        lblCurrentAverage.setVisible(true);
        lblCurrentAverage.setForeground(purple);
        scoresheetPanel.add(lblCurrentAverage);
        
        lblCurrentAverageVal.setLocation(385,70);
        lblCurrentAverageVal.setSize(30,40);
        lblCurrentAverageVal.setText("0.00");
        lblCurrentAverageVal.setVisible(true);
        lblCurrentAverageVal.setForeground(purple);
        scoresheetPanel.add(lblCurrentAverageVal);
        
        btnAddDozen.setLocation(40,473);
        btnAddDozen.setSize(100,40);
        btnAddDozen.setText("Add Dozen");
        btnAddDozen.addActionListener(e->addDozen());
        btnAddDozen.setBackground(purple);
        btnAddDozen.setForeground(white);
        scoresheetPanel.add(btnAddDozen);
        
        btnMarkSSComplete.setLocation(420,550);
        btnMarkSSComplete.setSize(150,40);
        btnMarkSSComplete.setText("Mark as Complete");
        btnMarkSSComplete.addActionListener(e->markSSComplete());
        btnMarkSSComplete.setForeground(white);
        btnMarkSSComplete.setBackground(purple);
        scoresheetPanel.add(btnMarkSSComplete);
        
        btnX.setLocation(161,472);
        btnX.setSize(50,40);
        btnX.setText("X");
        btnX.addActionListener(e->btnX_Click());
        btnX.setBackground(yellow);
        scoresheetPanel.add(btnX);
        
        btn10.setLocation(220,472);
        btn10.setSize(50,40);
        btn10.setText("10");
        btn10.addActionListener(e->btn10_Click());
        btn10.setBackground(yellow);
        scoresheetPanel.add(btn10);
        
        btn9.setLocation(278,472);
        btn9.setSize(50,40);
        btn9.setText("9");
        btn9.addActionListener(e->btn9_Click());
        btn9.setBackground(yellow);
        scoresheetPanel.add(btn9);
        
        btn8.setLocation(334,472);
        btn8.setSize(50,40);
        btn8.setText("8");
        btn8.setBackground(red);
        btn8.addActionListener(e->btn8_Click());
        scoresheetPanel.add(btn8);
        
        btn7.setLocation(390,472);
        btn7.setSize(50,40);
        btn7.setText("7");
        btn7.setBackground(red);
        btn7.addActionListener(e->btn7_Click());
        scoresheetPanel.add(btn7);
        
        btn6.setLocation(445,472);
        btn6.setSize(50,40);
        btn6.setText("6");
        btn6.setBackground(blue);
        btn6.addActionListener(e->btn6_Click());
        scoresheetPanel.add(btn6);
        
        btn5.setLocation(502,472);
        btn5.setSize(50,40);
        btn5.setText("5");
        btn5.setBackground(blue);
        btn5.addActionListener(e->btn5_Click());
        scoresheetPanel.add(btn5);
        
        btn4.setLocation(558,472);
        btn4.setSize(50,40);
        btn4.setText("4");
        btn4.addActionListener(e->btn4_Click());
        btn4.setBackground(black);
        btn4.setForeground(white);
        scoresheetPanel.add(btn4);
        
        btn3.setLocation(613,472);
        btn3.setSize(50,40);
        btn3.setText("3");
        btn3.addActionListener(e->btn3_Click());
        btn3.setBackground(black);
        btn3.setForeground(white);
        scoresheetPanel.add(btn3);
        
        btn2.setLocation(669,472);
        btn2.setSize(50,40);
        btn2.setText("2");
        btn2.addActionListener(e->btn2_Click());
        btn2.setBackground(white);
        scoresheetPanel.add(btn2);
        
        btn1.setLocation(725,472);
        btn1.setSize(50,40);
        btn1.setText("1");
        btn1.addActionListener(e->btn1_Click());
        btn1.setBackground(white);
        scoresheetPanel.add(btn1);
        
        btnM.setLocation(784,472);
        btnM.setSize(50,40);
        btnM.setText("M");
        btnM.setBackground(green);
        btnM.addActionListener(e->btnM_Click());
        scoresheetPanel.add(btnM);
        
        lblFinalTotal.setLocation(725,375);
        lblFinalTotal.setSize(75,50);
        lblFinalTotal.setText("Final Total");
        lblFinalTotal.setVisible(true);
        lblFinalTotal.setForeground(purple);
        scoresheetPanel.add(lblFinalTotal);
        
        lblFinalTotalVal.setLocation(800,375);
        lblFinalTotalVal.setSize(75,50);
        lblFinalTotalVal.setText("0");
        lblFinalTotalVal.setVisible(true);
        lblFinalTotalVal.setForeground(purple);
        scoresheetPanel.add(lblFinalTotalVal);
        
        scoresheetTableScroll.setLocation(12,175);
        scoresheetTableScroll.setSize(975,215);
        scoresheetPanel.add(scoresheetTableScroll);
    }
    
    /**
     * statistics panel initialisations
     */
    public void initStats()
    {
        btnReadStatsFromFile_Click();
        refreshStatsTable();
        
        lblStatsSearchType.setLocation(50,400);
        lblStatsSearchType.setSize(150,50);
        lblStatsSearchType.setText("Search Type");
        //# lblRecordSearchType.setBackground(customLblColour);
        lblRecordSearchType.setForeground(purple);
        statsPanel.add(lblStatsSearchType);
        
        cbxStatsSearchType.setLocation(200,400);
        cbxStatsSearchType.setSize(150,50);
        cbxStatsSearchType.setEditable(false);
        cbxStatsSearchType.setBackground(white);
        cbxStatsSearchType.setForeground(black);
        statsPanel.add(cbxStatsSearchType);
        
        lblSearchStat.setLocation(50,500);
        lblSearchStat.setSize(150,50);
        lblSearchStat.setText("Search Stats");
        //#lblSearchRecord.setBackground(customLblColour);
        lblSearchRecord.setForeground(purple);
        statsPanel.add(lblSearchStat);
        
        lblSortStats.setLocation(400,500);
        lblSortStats.setSize(150,50);
        lblSortStats.setText("Sort Stats");
        lblSortStats.setForeground(purple);
        statsPanel.add(lblSortStats);
        
        lblStatsSortType.setLocation(400,400);
        lblStatsSortType.setSize(150,50);
        lblStatsSortType.setText("Sort Type");
        lblStatsSortType.setForeground(purple);
        statsPanel.add(lblStatsSortType);
        
        cbxStatsSortType.setLocation(550,400);
        cbxStatsSortType.setSize(150,50);
        cbxStatsSortType.setEditable(false);
        cbxStatsSortType.setBackground(white);
        cbxStatsSortType.setForeground(black);
        statsPanel.add(cbxStatsSortType);
        
        btnSortStats.setLocation(550,500);
        btnSortStats.setSize(150,50);
        btnSortStats.setText("Sort Stats");
        btnSortStats.addActionListener(e->sortStats());
        btnSortStats.setBackground(yellow);
        btnSortStats.setForeground(black);
        statsPanel.add(btnSortStats);
        
        statsSearch.setLocation(200,500);
        statsSearch.setSize(150,50);
        statsSearch.setText("Search Stats");
        statsSearch.addActionListener(e->searchStats());
        statsSearch.setBackground(yellow);
        statsSearch.setForeground(black);
        statsPanel.add(statsSearch);
        
        btnRefreshStatsTable.setLocation(150,600);
        btnRefreshStatsTable.setSize(150,50);
        btnRefreshStatsTable.setText("Refresh Table");
        btnRefreshStatsTable.addActionListener(e->refreshStatsTable());
        btnRefreshStatsTable.setBackground(yellow);
        btnRefreshRecordsTable.setForeground(black);
        statsPanel.add(btnRefreshStatsTable);
        
        btnStatsWelcomeNav.setLocation(350,600);
        btnStatsWelcomeNav.setSize(150,50);
        btnStatsWelcomeNav.setText("Welcome Panel");
        btnStatsWelcomeNav.addActionListener(e->welcomeNav());
        btnStatsWelcomeNav.setBackground(yellow);
        btnSSRecWelcomeNav.setForeground(black);
        statsPanel.add(btnStatsWelcomeNav);
        
        statsTableScroll.setLocation(30,30);
        statsTableScroll.setSize(700,350);
        statsPanel.add(statsTableScroll);        
    }
    
    /**
     * admin panel initialisations
     */
    public void initAdmin()
    {       
        cbxAdminSortType.setLocation(250,400);
        cbxAdminSortType.setSize(100,50);
        cbxAdminSortType.setEditable(false);
        cbxAdminSortType.setOpaque(true);
        cbxAdminSortType.setBackground(white);
        //# cbxAdminSortType.setForeground(customTxtColour);
        adminPanel.add(cbxAdminSortType);
        
        btnSortArchers.setLocation(250,450);
        btnSortArchers.setSize(150,50);
        btnSortArchers.setText("Sort");
        btnSortArchers.setBackground(yellow);
        btnSortArchers.setForeground(black);
        btnSortArchers.addActionListener(e->sortArcherProfiles());
        adminPanel.add(btnSortArchers);
        
        cbxAdminSearchType.setLocation(50,400);
        cbxAdminSearchType.setSize(100,50);
        cbxAdminSearchType.setEditable(false);
        cbxAdminSearchType.setOpaque(true);
        cbxAdminSearchType.setBackground(white);
        //# cbxAdminSearchType.setForeground(customTxtColour);
        adminPanel.add(cbxAdminSearchType);
        
        btnSearchArchers.setLocation(50,450);
        btnSearchArchers.setSize(150,50);
        btnSearchArchers.setText("Search");
        btnSearchArchers.setBackground(yellow);
        btnSearchArchers.setForeground(black);
        btnSearchArchers.addActionListener(e->searchArcherProfiles());
        adminPanel.add(btnSearchArchers);
        
        btnRefreshAdminTable.setLocation(450,400);
        btnRefreshAdminTable.setSize(150,50);
        btnRefreshAdminTable.setText("Refresh Table");
        btnRefreshAdminTable.setBackground(yellow);
        btnRefreshAdminTable.setForeground(black);
        btnRefreshAdminTable.addActionListener(e->refreshAdminTable());
        adminPanel.add(btnRefreshAdminTable);
        
        btnAdWelcomeNav.setLocation(450,500);
        btnAdWelcomeNav.setSize(150,50);
        btnAdWelcomeNav.setText("Welcome Panel");
        btnAdWelcomeNav.setBackground(yellow);
        btnAdWelcomeNav.setForeground(black);
        btnAdWelcomeNav.addActionListener(e->adminWelcomeNav());
        adminPanel.add(btnAdWelcomeNav);
        
        adminSSTableScroll.setLocation(30,30);
        adminSSTableScroll.setSize(700,350);
        adminSSTableScroll.setForeground(black);
        adminPanel.add(adminSSTableScroll);
        
        readArchersFromFile();
        refreshAdminTable();
    }
    
    /**
     * pop-up windows used to display message of invalid details to the user
     * the text fields are reset if the user inputs incorrect details
     * if the details are correct, the user is informed and is then taken to the new song panel
     */
    public void btnLogin_Click()
    {
        String txtUsername = tfUsername.getText();
        String txtPassword = pwfPassword.getText();
        if (txtUsername.equals(currentUsername)==false)
        {
            JOptionPane.showMessageDialog(null, "Incorrect Username");
            tfUsername.setText("");
            pwfPassword.setText("");
        }
        else if (txtPassword.equals(currentPassword)==false)
        {
            JOptionPane.showMessageDialog(null, "Incorrect Password");
            tfUsername.setText("");
            pwfPassword.setText("");
        }
        else
        {
            JOptionPane.showMessageDialog(null, "Login Successfull");
            theTabs.setSelectedIndex(2);
            tfUsername.setText("");
            pwfPassword.setText("");
            btnSSArchersNav.setVisible(false);
        }
    }
    
    /**
     * pop-up windows used to display message of invalid details to the user
     * the text fields are reset if the user inputs incorrect details
     * if the details are correct, the user is informed and is then taken to the new song panel
     */
    public void btnAdminLogin_Click()
    {
        String txtAdminUsername = tfUsername.getText();
        String txtAdminPassword = pwfPassword.getText();
        if (txtAdminUsername.equals(AdminUsername)==false)
        {
            JOptionPane.showMessageDialog(null, "Incorrect Username");
            tfUsername.setText("");
            pwfPassword.setText("");
        }
        else if (txtAdminPassword.equals(AdminPassword)==false)
        {
            JOptionPane.showMessageDialog(null, "Incorrect Password");
            tfUsername.setText("");
            pwfPassword.setText("");
        }
        else
        {
            JOptionPane.showMessageDialog(null, "Login Successfull");
            theTabs.setSelectedIndex(3);
            tfUsername.setText("");
            pwfPassword.setText("");
            btnSSArchersNav.setVisible(true);
        }
        Archer[] tempArcherArray = new Archer[100];
        int tempPosition = 0;
        for (int i=0; i<arList.totalRecords; i++)
        {
            Archer tempAR = arList.allArchers[i];
            String tempArcher = tempAR.surname;
            if (arList.allArchers[i].username.equals(txtAdminUsername))
            {
                if (arList.allArchers[i].password.equals(txtAdminPassword))
                {
                    JOptionPane.showMessageDialog(null, "Login Successfull");
                    theTabs.setSelectedIndex(2);
                    ar.activeUserAgbNum = arList.allArchers[i].agbNum;
                    tfUsername.setText("");
                    pwfPassword.setText("");
                    btnReadStatsFromFile_Click();
                    refreshStatsTable();
                }
                else
                {
                    JOptionPane.showMessageDialog(null, "Incorrect Password");    
                }
                tempPosition++;
            }
        }
        if ((tempPosition == 0)==true)
        {
            JOptionPane.showMessageDialog(null, "Profile Not Found");    
        }
    }
    
    /**
     * navigation methods are used to set the curently active tabs
     */
    public void btnLogout_Click()
    {
        theTabs.setSelectedIndex(0);
    }
    
    public void welcomeNav()
    {
        theTabs.setSelectedIndex(2);
    }
    
    public void adminWelcomeNav()
    {
        theTabs.setSelectedIndex(3);
    }
    
    public void equipmentNav()
    {
        theTabs.setSelectedIndex(4);
    }
    
    public void recordsNav()
    {
        theTabs.setSelectedIndex(5);
    }
    
    public void recordSSNav()
    {
        theTabs.setSelectedIndex(6);
    }
    
    public void createScoresheetNav()
    {
        theTabs.setSelectedIndex(7);
    }
    
    public void statsNav()
    {
        theTabs.setSelectedIndex(9);
    }
    
    public void adminNav()
    {
        theTabs.setSelectedIndex(10);
    }
    
    /**
     * calls the method to read from the records file
     */
    public void btnReadRecordsFromFile_Click()
    {
        rec.readRecordsFromFile();
        refreshRecordsTable();
    }
    
    /**
     * used to add a club record by extracting the inputted values
     * the inputted fields are passed through validation procedures to ensure the data is acceptable
     * the inputted distance undergoes a range check to ensure it is between 10 and 100
     */
    public void addClubRecord_Click()
    {
        if (Integer.parseInt(tfDistance.getText()) > 100)
        {
            JOptionPane.showMessageDialog(null,"Distance must be less than 100");    
        }
        else if (Integer.parseInt(tfDistance.getText()) < 10)
        {
            JOptionPane.showMessageDialog(null,"Distance must be greater than 10");    
        }
        else if ((tfRecordRoundName.getText().equals("") || tfRecordScore.getText().equals("") || tfDistance.getText().equals(""))==true)
        {
            JOptionPane.showMessageDialog(null, "Data Entry Missing");    
        }
        else
        {
            rec.recordRoundName = tfRecordRoundName.getText();
            rec.recordScore = Integer.parseInt(tfRecordScore.getText());
            rec.distance = Integer.parseInt(tfDistance.getText());
            rec.distanceUnit = cbxDistanceUnits.getSelectedItem() + "";
            rec.season = cbxSeason.getSelectedItem()+"";
            Record tempRec[] = new Record[1];    
        }
    }
    
    /**
     * used to add a new archer by extracting the inputted values and adding them to an array
     * validation is used to ensure only correct inputs can be accepted
     * a mixture of presence, range and format checks are used to validate the data entries
     */
    public void addNewArcher()
    {
             
        if ((tfForename.getText().equals("") || tfSurname.getText().equals("") || tfAgbNum.getText().equals("") || tfAgeCategory.getText().equals("") ||  tfDob.getText().equals("") || tfBowStyle.getText().equals("") || tfGender.getText().equals(""))==true)
        {
            JOptionPane.showMessageDialog(null, "Data Entry Missing");
            tfForename.setText("");
            tfSurname.setText("");
            tfAgbNum.setText("");
            tfAgeCategory.setText("");
            tfDob.setText("");
            tfBowStyle.setText("");
            tfGender.setText("");
        }
        else if (tfAgbNum.getText().length() > 7)
        {
            JOptionPane.showMessageDialog(null, "Invalid Agb Num - too long");
            tfForename.setText("");
            tfSurname.setText("");
            tfAgbNum.setText("");
            tfAgeCategory.setText("");
            tfDob.setText("");
            tfBowStyle.setText("");
            tfGender.setText("");
        }
        else if (tfAgbNum.getText().length() < 7)
        {
            JOptionPane.showMessageDialog(null, "Invalid Agb Num - too short");    
            tfForename.setText("");
            tfSurname.setText("");
            tfAgbNum.setText("");
            tfAgeCategory.setText("");
            tfDob.setText("");
            tfBowStyle.setText("");
            tfGender.setText("");
        }
        else if (tfForename.getText().length() < 3)
        {
            JOptionPane.showMessageDialog(null, "Forename is too short"); 
            tfForename.setText("");
            tfSurname.setText("");
            tfAgbNum.setText("");
            tfAgeCategory.setText("");
            tfDob.setText("");
            tfBowStyle.setText("");
            tfGender.setText("");
        }
        else if (tfSurname.getText().length() < 3)
        {
            JOptionPane.showMessageDialog(null, "Surname is too short"); 
            tfForename.setText("");
            tfSurname.setText("");
            tfAgbNum.setText("");
            tfAgeCategory.setText("");
            tfDob.setText("");
            tfBowStyle.setText("");
            tfGender.setText("");
        }
        else if (tfDob.getText().contains("/")==false)
        {
            JOptionPane.showMessageDialog(null, "Invalid Dob - invalid format - must be dd/mm/yyyy");  
            tfForename.setText("");
            tfSurname.setText("");
            tfAgbNum.setText("");
            tfAgeCategory.setText("");
            tfDob.setText("");
            tfBowStyle.setText("");
            tfGender.setText("");
        }
        else if ((tfBowStyle.getText().equals("Compound") || tfBowStyle.getText().equals("Recurve") || tfBowStyle.getText().equals("Barebow") || tfBowStyle.getText().equals("Longbow"))==false)
        {
            JOptionPane.showMessageDialog(null, "Invalid Bow Style");  
            tfForename.setText("");
            tfSurname.setText("");
            tfAgbNum.setText("");
            tfAgeCategory.setText("");
            tfDob.setText("");
            tfBowStyle.setText("");
            tfGender.setText("");
        }
        else
        {
            //Archer[] tempArcher = new Archer[100];
            ar.forename = tfForename.getText();
            ar.surname = tfSurname.getText();
            ar.agbNum = tfAgbNum.getText();
            ar.ageCategory = tfAgeCategory.getText();
            ar.dob = tfDob.getText();
            ar.bowStyle = tfBowStyle.getText();
            ar.gender = tfGender.getText();
            
            String tempUsername = ar.surname + ar.forename.charAt(0);
            ar.username = tempUsername;
            
            Random rand = new Random();
            char randomCharUpper = (char) (65 + rand.nextInt(26));
            
            Random rnd = new Random();
            char randomCharLower = (char) (97 + rnd.nextInt(26));
            
            Random r = new Random();
            String tempInt = "";
            for (int i = 0; i<6; i++)
            {
                int randomInt = r.nextInt(9);
                tempInt = tempInt + (randomInt + "");
            }
            String tempPassword = randomCharUpper + randomCharLower + tempInt;
            ar.password = tempPassword;
            
            ar.addDetails();
            arList.totalRecords++;
            arList.writeArchersToFile();
            JOptionPane.showMessageDialog(null, "New Archer Added");
        }
    }
    
    /**
     * used to add an equipment set by extracting the inputted values and adding them to an array
     * validation is used to ensure only correct inputs can be accepted
     * a mixture of presence, range and a check on options for the bow style are used for the validation of equipment sets
     */
    public void btnAddEquipmentSet_Click()
    {
        String txtBowStyle = tfEqBowStyle.getText();
        if (txtBowStyle.equalsIgnoreCase("Compound")==true)
        {
            cbxReleaseAidType.setVisible(true);
        }
        
        if ((tfEqBowStyle.getText().equals("") || tfBowModelName.getText().equals("") || tfBowPoundage.getText().equals("") ||  tfArrowModelName.getText().equals("") || tfBowStyle.getText().equals(""))==true)
        {
            JOptionPane.showMessageDialog(null, "Data Entry Missing");
            tfEqBowStyle.setText("");
            tfBowModelName.setText("");
            tfBowPoundage.setText("");
            cbxReleaseAidType.setSelectedItem("-Not Compound-");
            tfArrowModelName.setText("");
        }
        else if (Double.parseDouble(tfBowPoundage.getText()) > 60.0)
        {
            JOptionPane.showMessageDialog(null, "Poundage must be lower than 60.0");
            tfEqBowStyle.setText("");
            tfBowModelName.setText("");
            tfBowPoundage.setText("");
            cbxReleaseAidType.setSelectedItem("-Not Compound-");
            tfArrowModelName.setText("");    
        }
        else if (Double.parseDouble(tfBowPoundage.getText()) < 6.0)
        {
            JOptionPane.showMessageDialog(null, "Poundage must be greater than 6.0");
            tfEqBowStyle.setText("");
            tfBowModelName.setText("");
            tfBowPoundage.setText("");
            cbxReleaseAidType.setSelectedItem("-Not Compound-");
            tfArrowModelName.setText("");    
        }
        else if ((tfBowModelName.getText().equals("Compound") || tfBowModelName.getText().equals("Recurve") || tfBowModelName.getText().equals("Barebow") || tfBowModelName.getText().equals("Longbow"))==false)
        {
            JOptionPane.showMessageDialog(null, "Invalid Bow Style");
            tfEqBowStyle.setText("");
            tfBowModelName.setText("");
            tfBowPoundage.setText("");
            cbxReleaseAidType.setSelectedItem("-Not Compound-");
            tfArrowModelName.setText("");    
        }
        else
        {
            eq.bowStyle = tfEqBowStyle.getText();
            eq.bowModel = tfBowModelName.getText();
            double bowPoundage = Double.parseDouble(tfBowPoundage.getText());
            eq.bowPoundage = bowPoundage;
            String txtReleaseAidType = (String) cbxReleaseAidType.getSelectedItem();
            eq.arrowModel = tfArrowModelName.getText(); 
            JOptionPane.showMessageDialog(null, "Equipment Set Added");    
        }
    }
    
    /**
     * used to read the archers file to populate the display table on the admin panel
     */
    public void readArchersFromFile()
    {
        arList.readArchersFromFile();
        refreshAdminTable();
    }
    
    /**
     * /**
     * used to read the scores file to populate the display table on the statistics panel
     */
    public void btnReadStatsFromFile_Click()
    {
        stat.readScoresFromFile();
        refreshStatsTable();
    }
    
    
    /**
     * used to update the display table after an action has been performed
     */
    public void refreshStatsTable()
    {
        removeRowsFromStats();
        addRowsToStats();
    }
    
    /**
     * removes all data from the display table so it can be re-populated
     */
    public void removeRowsFromStats()
    {
        int numOfRows = statsModel.getRowCount();
        int lastRow = numOfRows - 1;
        if (lastRow >= 0)
        {
            for (int i=lastRow; i>=0; i--)
            {
                statsModel.removeRow(i);
            }
        }    
    }
    
    /**
     * used to re-populate the dislpay table with new data
     */
    public void addRowsToStats()
    {
        int lastRow = stat.totalRecords;
        for (int i=0; i<lastRow; i++)
        {
            Statistics tempStat = stat.allStats[i];
            String[] dataForTable = new String[4];
            dataForTable[0] = tempStat.roundName;
            dataForTable[1] = tempStat.roundScore+"";
            dataForTable[2] = tempStat.roundGolds+"";
            dataForTable[3] = tempStat.roundHits+"";
            statsModel.addRow(dataForTable);
        }     
    }
    
    /**
     * used to update the display table after an action has been performed
     */
    public void refreshAdminTable()
    {
        removeRowsFromAdmin();
        addRowsToAdmin();
    }
    
    /**
     * used to re-populate the dislpay table with new data
     */
    public void addRowsToAdmin()
    {
        int lastRow = arList.totalRecords;
        for (int i=0; i<lastRow; i++)
        {
            Archer tempAR = arList.allArchers[i];
            String[] dataForTable = new String[9];
            dataForTable[0] = tempAR.forename;
            dataForTable[1] = tempAR.surname;
            dataForTable[2] = tempAR.agbNum;
            dataForTable[3] = tempAR.ageCategory;
            dataForTable[4] = tempAR.dob;
            dataForTable[5] = tempAR.bowStyle;
            dataForTable[6] = tempAR.gender;
            adminSSModel.addRow(dataForTable);
        }  
    }
    
    /**
     * removes all data from the display table so it can be re-populated
     */
    public void removeRowsFromAdmin()
    {
        int numOfRows = adminSSModel.getRowCount();
        int lastRow = numOfRows - 1;
        if (lastRow >= 0)
        {
            for (int i=lastRow; i>=0; i--)
            {
                adminSSModel.removeRow(i);
            }
        }
    }
    
    /**
     * uses linear searches to search the archer array based on a user specified parameter
     * validation is used to identify if an input has not been made and produce an error message for the user
     */
    public void searchArcherProfiles()
    {
        String txtSelectedSearch = cbxAdminSearchType.getSelectedItem() + "";
        if (cbxAdminSearchType.getSelectedItem().equals("-None-"))
        {
            JOptionPane.showMessageDialog(null, "No Search Selected");
            refreshAdminTable();    
        }
        else if (cbxAdminSearchType.getSelectedItem().equals("Forename"))
        {
            Archer[] tempArcherArray = new Archer[100];
            int tempPosition = 0;
            String searchForename = JOptionPane.showInputDialog("Forename of the Archer being Searched");
            for (int i=0; i<rec.totalRecords; i++)
            {
                Archer tempAR = arList.allArchers[i];
                String tempArcher = tempAR.forename;
                if (arList.allArchers[i].forename.equals(searchForename))
                {
                    tempArcherArray[tempPosition] = arList.allArchers[i];
                    tempPosition++;
                }
            }
            if (searchForename.equals(""))
            {
                JOptionPane.showMessageDialog(null, "No Forname Specified");
                refreshRecordsTable();
            }
            else if (tempPosition == 0)
            {
                JOptionPane.showMessageDialog(null, "Forename not present");
            }
            else
            {
                removeRowsFromAdmin();
                for (int i=0; i<tempPosition; i++)
                {
                    Archer tempArcher = tempArcherArray[i];
                    String[] tempArray = new String[6];
                    tempArray[0] = tempArcher.forename;
                    tempArray[1] = tempArcher.surname;
                    tempArray[2] = tempArcher.agbNum;
                    tempArray[3] = tempArcher.ageCategory;
                    tempArray[4] = tempArcher.dob;
                    tempArray[5] = tempArcher.bowStyle;
                    tempArray[6] = tempArcher.gender;
                    adminSSModel.addRow(tempArray);
                }  
            }
        }
        else if (cbxAdminSearchType.getSelectedItem().equals("Surname"))
        {
            Archer[] tempArcherArray = new Archer[100];
            int tempPosition = 0;
            String searchSurname = JOptionPane.showInputDialog("Surname of the Archer being Searched");
            for (int i=0; i<arList.totalRecords; i++)
            {
                Archer tempAR = arList.allArchers[i];
                String tempArcher = tempAR.surname;
                if (arList.allArchers[i].surname.equals(searchSurname))
                {
                    tempArcherArray[tempPosition] = arList.allArchers[i];
                    tempPosition++;
                }
            }
            if (searchSurname.equals(""))
            {
                JOptionPane.showMessageDialog(null, "No Surname Specified");
                refreshAdminTable();
            }
            else if (tempPosition == 0)
            {
                JOptionPane.showMessageDialog(null, "Surname not within the system");
            }
            else
            {
                removeRowsFromAdmin();
                for (int i=0; i<tempPosition; i++)
                {
                    Archer tempArcher = tempArcherArray[i];
                    String[] tempArray = new String[6];
                    tempArray[0] = tempArcher.forename;
                    tempArray[1] = tempArcher.surname;
                    tempArray[2] = tempArcher.agbNum;
                    tempArray[3] = tempArcher.ageCategory;
                    tempArray[4] = tempArcher.dob;
                    tempArray[5] = tempArcher.bowStyle;
                    tempArray[6] = tempArcher.gender;
                    adminSSModel.addRow(tempArray);
                }        
            }   
        }
        else if (cbxAdminSearchType.getSelectedItem().equals("AGB Num"))
        {
            Archer[] tempArcherArray = new Archer[100];
            int tempPosition = 0;
            String searchAgbNum = JOptionPane.showInputDialog("AGB Number being Searched");
            for (int i=0; i<arList.totalRecords; i++)
            {
                Archer tempAR = arList.allArchers[i];
                String tempArcher = tempAR.agbNum;
                if (arList.allArchers[i].agbNum.equals(searchAgbNum))
                {
                    tempArcherArray[tempPosition] = arList.allArchers[i];
                    tempPosition++;
                }
            }
            if (searchAgbNum.equals(""))
            {
                JOptionPane.showMessageDialog(null, "No AGB Number Specified");
                refreshAdminTable();
            }
            else if (tempPosition == 0)
            {
                JOptionPane.showMessageDialog(null, "AGB Number not within the system");
            }
            else
            {
                removeRowsFromAdmin();
                for (int i=0; i<tempPosition; i++)
                {
                    Archer tempArcher = tempArcherArray[i];
                    String[] tempArray = new String[6];
                    tempArray[0] = tempArcher.forename;
                    tempArray[1] = tempArcher.surname;
                    tempArray[2] = tempArcher.agbNum;
                    tempArray[3] = tempArcher.ageCategory;
                    tempArray[4] = tempArcher.dob;
                    tempArray[5] = tempArcher.bowStyle;
                    //tempArray[6] = tempArcher.gender;
                    adminSSModel.addRow(tempArray);
                }    
            }        
        }
    }    
    
    /**
     * calls the methods used to sort the archer array and re-populate the display table
     */
    public void sortArcherProfiles()
    {
        String txtSelectedSort = cbxAdminSortType.getSelectedItem() + "";
        if (txtSelectedSort == ("-None-"))
        {
            JOptionPane.showMessageDialog(null, "No Sort Type Selected");
        }
        else if (txtSelectedSort == ("Forename"))
        {
            arList.sortByForename();
            refreshAdminTable();
        }
        else if (txtSelectedSort == ("Surname"))
        {
            arList.sortBySurname();
            refreshAdminTable();
        }
        else if (txtSelectedSort == ("AGB Number"))
        {
            arList.sortByAgbNum();
            refreshAdminTable();
        }
    }
    
    /**
     * reads the records file and updates the display table with the read data
     */
    public void readRecordsFromFile()
    {
        rec.readRecordsFromFile();
        refreshRecordsTable();
    }
    
    /**
     * used to update the display table on the records panel
     */
    public void refreshRecordsTable()
    {
        removeRowsFromRecords();
        addRowsToRecords();
    }
    
    /**
     * adds the processed data to the display table by starting at the beginning of the 
     * temporary array and adding rows of data until the end of the array is reached
     */
    public void addRowsToRecords()
    {
        int lastRow = rec.totalRecords;
        for (int i=0; i<lastRow; i++)
        {
            Record tempRec = rec.recordList[i];
            String[] dataForTable = new String[6];
            dataForTable[0] = tempRec.recordRoundName;
            dataForTable[1] = tempRec.recordScore + "";
            dataForTable[2] = tempRec.distance + "";
            dataForTable[3] = tempRec.distanceUnit;
            dataForTable[4] = tempRec.bowStyle;
            dataForTable[5] = tempRec.season;
            recordModel.addRow(dataForTable);
        }
    }
    
    /**
     * starting at the end of the table, the method removes the data from the table row by row
     */
    public void removeRowsFromRecords()
    {
        int numOfRows = recordModel.getRowCount();
        int lastRow = numOfRows - 1;
        if (lastRow >= 0)
        {
            for (int i=lastRow; i>=0; i--)
            {
                recordModel.removeRow(i);
            }
        }
    }
    
    /**
     * used to perform a specific search algorithm on the club records based upon the user's specified search parameter
     * the input is validated to enure a search paramenter has been entered and produces an error message if not
     */
    public void searchClubRecords()
    {
        if (cbxRecordSearchType.getSelectedItem().equals("Round Name"))
        {
            Record[] tempRecordArray = new Record[100];
            int tempPosition = 0;
            String searchRound = JOptionPane.showInputDialog("Name of Round being Searched");
            for (int i=0; i<rec.totalRecords; i++)
            {
                Record recTemp = rec.recordList[i];
                String tempRecord = recTemp.recordRoundName;
                if (rec.recordList[i].recordRoundName.equals(searchRound))
                {
                    tempRecordArray[tempPosition] = rec.recordList[i];
                    tempPosition++;
                }
            }
            if (searchRound.equals(""))
            {
                JOptionPane.showMessageDialog(null, "No Search Round Specified");
                refreshRecordsTable();
            }
            else if (tempPosition == 0)
            {
                JOptionPane.showMessageDialog(null, "Round not present");
            }
            else
            {
                removeRowsFromRecords();
                for (int i=0; i<tempPosition; i++)
                {
                    Record recTemp = tempRecordArray[i];
                    String[] tempArray = new String[6];
                    tempArray[0] = recTemp.recordRoundName;
                    tempArray[1] = "" + recTemp.recordScore;
                    tempArray[2] = "" + recTemp.distance;
                    tempArray[3] = recTemp.distanceUnit;
                    tempArray[4] = recTemp.bowStyle;
                    tempArray[5] = recTemp.season;
                    recordModel.addRow(tempArray);
                }    
            }
        }
        else if (cbxRecordSearchType.getSelectedItem().equals("Score"))
        {
            Record[] tempRecordArray = new Record[100];
            int tempPosition = 0;
            String stringSearchScore = JOptionPane.showInputDialog("Score Value being Searched");
            int searchScore = Integer.parseInt(stringSearchScore);
            for (int i=0; i<rec.totalRecords; i++)
            {
                Record recTemp = rec.recordList[i];
                int tempRecord = recTemp.recordScore;
                if (rec.recordList[i].recordScore == (searchScore))
                {
                    tempRecordArray[tempPosition] = rec.recordList[i];
                    tempPosition++;
                }
            }
            if (stringSearchScore.equals(""))
            {
                JOptionPane.showMessageDialog(null, "No Score Specified");
                refreshRecordsTable();
            }
            else if (tempPosition == 0)
            {
                JOptionPane.showMessageDialog(null, "Score not within the system");
            }
            else
            {
                removeRowsFromRecords();
                for (int i=0; i<tempPosition; i++)
                {
                    Record recTemp = tempRecordArray[i];
                    String[] tempArray = new String[6];
                    tempArray[0] = recTemp.recordRoundName;
                    tempArray[1] = "" + recTemp.recordScore;
                    tempArray[2] = "" + recTemp.distance;
                    tempArray[3] = recTemp.distanceUnit;
                    tempArray[4] = recTemp.bowStyle;
                    tempArray[5] = recTemp.season;
                    recordModel.addRow(tempArray);
                }     
            }   
        }
        else if (cbxRecordSearchType.getSelectedItem().equals("Bow Style"))
        {
            Record[] tempRecordArray = new Record[100];
            int tempPosition = 0;
            String searchBowStyle = JOptionPane.showInputDialog("Name of Bow Style being Searched");
            if (searchBowStyle.equals(""))
            {
                JOptionPane.showMessageDialog(null, "No Bow Style Specified");
                refreshRecordsTable();
            }
            else if (tempPosition == 0)
            {
                JOptionPane.showMessageDialog(null, "Bow Style not within the system");
            }
            else
            {
                for (int i=0; i<rec.totalRecords; i++)
                {
                    Record recTemp = rec.recordList[i];
                    String tempRecord = recTemp.bowStyle;
                    if (rec.recordList[i].bowStyle.equals(searchBowStyle))
                    {
                        tempRecordArray[tempPosition] = rec.recordList[i];
                        tempPosition++;
                    }
                }
                removeRowsFromRecords();
                for (int i=0; i<tempPosition; i++)
                {
                    Record recTemp = tempRecordArray[i];
                    String[] tempArray = new String[6];
                    tempArray[0] = recTemp.recordRoundName;
                    tempArray[1] = "" + recTemp.recordScore;
                    tempArray[2] = "" + recTemp.distance;
                    tempArray[3] = recTemp.distanceUnit;
                    tempArray[4] = recTemp.bowStyle;
                    tempArray[5] = recTemp.season;
                    recordModel.addRow(tempArray);
                }  
            }    
        }
    }
    
    /**
     * This method calls the relevant sorting method from the Record entity based
     * upon the users specification within the sort type drop-down box
     */
    public void sortClubRecords()
    {
        if (cbxRecordSortType.getSelectedItem().equals("Round"))
        {
            rec.sortClubRecordsByRound();
            refreshRecordsTable();
        }
        else if (cbxRecordSortType.getSelectedItem().equals("Score"))
        {
            rec.sortClubRecordsByScore();
            refreshRecordsTable();
        }
        else if (cbxRecordSortType.getSelectedItem().equals("Season"))
        {
            rec.sortClubRecordsBySeason();
            refreshRecordsTable();
        }
    }
    
    /**
     * This method calls the relevant sorting method from the Statistics entity based
     * upon the users specification within the sort type drop-down box
     */
    public void sortStats()
    {
        if (cbxStatsSortType.getSelectedItem().equals("Round"))
        {
            stat.sortClubRecordsByRound();
            refreshStatsTable();
        }
        else if (cbxStatsSortType.getSelectedItem().equals("Score"))
        {
            stat.sortClubRecordsByScore();
            refreshStatsTable();
        }
        else if (cbxStatsSortType.getSelectedItem().equals("Golds"))
        {
            stat.sortClubRecordsByGolds();
            refreshStatsTable();
        }    
    }
    
    /**
     * used to perform a specific search algorithm on the statistics table based upon 
     * the user's specified search parameter
     */
    public void searchStats()
    {
        if (cbxRecordSearchType.getSelectedItem().equals("Round Name"))
        {
            Statistics[] tempStatArray = new Statistics[100];
            int tempPosition = 0;
            String searchRound = JOptionPane.showInputDialog("Name of Round being Searched");
            for (int i=0; i<rec.totalRecords; i++)
            {
                Statistics statTemp = stat.allStats[i];
                String tempStat = statTemp.roundName;
                if (rec.recordList[i].recordRoundName.equals(searchRound))
                {
                    tempStatArray[tempPosition] = stat.allStats[i];
                    tempPosition++;
                }
            }
            if (searchRound.equals(""))
            {
                JOptionPane.showMessageDialog(null, "No Search Round Specified");
                refreshStatsTable();
            }
            else if (tempPosition == 0)
            {
                JOptionPane.showMessageDialog(null, "Round not present");
            }
            else
            {
                removeRowsFromStats();
                for (int i=0; i<tempPosition; i++)
                {
                    Statistics statTemp = tempStatArray[i];
                    String[] tempArray = new String[4];
                    tempArray[0] = statTemp.roundName;
                    tempArray[1] = "" + statTemp.roundScore;
                    tempArray[2] = "" + statTemp.roundGolds;
                    tempArray[3] = "" + statTemp.roundHits;
                    statsModel.addRow(tempArray);
                }     
            }
        }
        else if (cbxRecordSearchType.getSelectedItem().equals("Score"))
        {
            Statistics[] tempStatArray = new Statistics[100];
            int tempPosition = 0;
            String stringSearchScore = JOptionPane.showInputDialog("Score Value being Searched");
            int searchScore = Integer.parseInt(stringSearchScore);
            for (int i=0; i<rec.totalRecords; i++)
            {
                Statistics statTemp = stat.allStats[i];
                int tempStat = statTemp.roundScore;
                if (stat.allStats[i].roundScore == (searchScore))
                {
                    tempStatArray[tempPosition] = stat.allStats[i];
                    tempPosition++;
                }
            }
            if (stringSearchScore.equals(""))
            {
                JOptionPane.showMessageDialog(null, "No Score Specified");
                refreshStatsTable();
            }
            else if (tempPosition == 0)
            {
                JOptionPane.showMessageDialog(null, "Score not within the system");
            }
            else
            {
                removeRowsFromStats();
                for (int i=0; i<tempPosition; i++)
                {
                    Statistics statTemp = tempStatArray[i];
                    String[] tempArray = new String[4];
                    tempArray[0] = statTemp.roundName;
                    tempArray[1] = "" + statTemp.roundScore;
                    tempArray[2] = "" + statTemp.roundGolds;
                    tempArray[3] = "" + statTemp.roundHits;
                    statsModel.addRow(tempArray);
                }     
            }   
        }    
    }
    
    /**
     * This method calculates the total number of rows in the table and starting at 
     * the last row, removes each row
     */
    public void removeRowsFromScoresheet()
    {
        int numOfRows = scoresheetModel.getRowCount();
        int lastRow = numOfRows - 1;
        if (lastRow >= 0)
        {
            for (int i=lastRow; i>=0; i--)
            {
                scoresheetModel.removeRow(i);
            }
        }
    }
    
    /**
     * takes the specified round and adds the correct number of rows to the scoresheet table for the round
     * validation is used to ensure a selection is made
     */
    public void createScoresheet()
    {
        removeRowsFromScoresheet();
        sc = new Scoresheet();
        
        String selectedRound = "" + cbxRound.getSelectedItem();
        if (selectedRound.equals("-None-")==true)
        {
            JOptionPane.showMessageDialog(null, "No Round Selected");    
        }
        else if ((selectedRound.equals("York")||selectedRound.equals("Hereford")||selectedRound.equals("Bristol I-V")||selectedRound.equals("Metric I-V")||selectedRound.equals("WA 1440"))==true)
        {
            sc.roundLength = 12;
        }
        else if ((selectedRound.equals("St George")||selectedRound.equals("Albion")||selectedRound.equals("Windsor"))==true)
        {
            sc.roundLength = 9;
        }
        else if (selectedRound.equals("Western")==true)
        {
            sc.roundLength = 8;
        }
        else if ((selectedRound.equals("National")||selectedRound.equals("WA 720")||selectedRound.equals("Stafford")||selectedRound.equals("Worcester"))==true)
        {
            sc.roundLength = 6;
        }
        else if (selectedRound.equals("Frostbite")==true)
        {
            sc.roundLength = 3;    
        }
        else if (selectedRound.equals("Warick")==true)
        {
            sc.roundLength = 4;    
        }
        else if (selectedRound.equals("American")==true)
        {
            sc.roundLength = 7;
            addHalfDozen();
        }
        else if (selectedRound.equals("St Nicholas")==true)
        {
            sc.roundLength = 7;
        }
        else if ((selectedRound.equals("WA 18m")||selectedRound.equals("WA 25m")||selectedRound.equals("Vegas")||selectedRound.equals("Portsmouth"))==true)
        {
            sc.roundLength = 5;
        }
        else if ((selectedRound.equals("Bray I")||selectedRound.equals("Bray II"))==true)
        {
            sc.roundLength = 3;
        }
        scoresheetModel.setRowCount(sc.roundLength);
        lblSSRoundName.setText(selectedRound);
        for (int i = 0; i < sc.roundLength; i++)
        {
            scoresheetModel.setValueAt((i+1)+"",i,0);
        }
        theTabs.setSelectedIndex(8);
    }
    
    /**
     * used to update the scoresheet table as arrow values are inputted
     * calaculations are performed here for re-ordering the table, end & dozen total, hits and golds
     */
    public void updateScoresheet(Scoresheet sc)
    {
        for (int i = 0; i < sc.notFirstArrow; i++)
        {
            String arrow;
            if (sc.end[i] == 11)
            {
                arrow = "X";
            }
            else if (sc.end[i] == -1)
            {
                arrow = "M";
            }
            else
            {
                arrow = sc.end[i] + "";
            }
            scoresheetModel.setValueAt(arrow,sc.dozen - 1, i + ((sc.endNum * 7) + 1));
        }
        sc.averageArrowVal = sc.averageArrowValDbl + "";
        lblCurrentAverageVal.setText(sc.averageArrowVal);
        if (sc.notFirstArrow == 6)
        {
            scoresheetModel.setValueAt(sc.endTotal,sc.dozen - 1, (sc.endNum + 1) * 7);
            sc.scoreEnd();
            if (sc.endNum == 2)
            {
                scoresheetModel.setValueAt(sc.dozenTotal,sc.dozen - 1, 15);
                scoresheetModel.setValueAt(sc.dozenHits, sc.dozen - 1, 16);
                scoresheetModel.setValueAt(sc.dozenGolds, sc.dozen - 1, 17);
                scoresheetModel.setValueAt(sc.runningTotal, sc.dozen - 1, 18);
                sc.scoreDozen();
            }
        }
        
        if (sc.dozen > sc.roundLength)
        {
            lblFinalTotalVal.setText(sc.finalTotal + ""); 
            JOptionPane.showMessageDialog(null,"Mark as complete to end, or add a dozen to keep scoring");   
        }
    }
    
    /**
     * This method adds the round name, final score, golds and hits from the scoresheet the user
     * has just completed to the statistics display table for viewing
     */
    public void markSSComplete()
    {
        String[] newTableData = new String[4];
        
        String statsRoundName = ""+cbxRound.getSelectedItem();
        String statsTotal = ""+sc.finalTotal;
        String statsGolds = ""+sc.golds;
        String statsHits = ""+sc.hits;
        
        newTableData[0] = statsRoundName;
        newTableData[1] = statsTotal;
        newTableData[2] = statsGolds;
        newTableData[3] = statsHits;
        statsModel.addRow(newTableData);
        
        theTabs.setSelectedIndex(9);
    }
    
    /**
     * This method is used to add an additional row to the current scoresheet aswell as
     * add the total rows needed when a scoresheet is created
     */
    public void addDozen()
    {
        sc.roundLength++;
        scoresheetModel.setRowCount(sc.roundLength);
        scoresheetModel.setValueAt(sc.roundLength, sc.roundLength - 1, 0);
    }
    
    /**
     * This method is used to add an additional half-dozen and is only used in the
     * creation of rounds that don't have a whole number of dozen e.g. American (7.5 dozen)
     */
    public void addHalfDozen()
    {
        sc.roundLength++;
        scoresheetModel.setRowCount(sc.roundLength/2);
        scoresheetModel.setValueAt(sc.roundLength/2, (sc.roundLength/2) - 1, 0);
    }
    
    /**
     * the following methods are used to set the arrow values that will be passed
     * as parameters into the scoresheet entity for use in the scoring methods
     */
    public void btnX_Click()
    {
        sc.scoreArrow(11);
        updateScoresheet(sc);
    }
    public void btn10_Click()
    {
        sc.scoreArrow(10);
        updateScoresheet(sc);
    }
    public void btn9_Click()
    {
        sc.scoreArrow(9);
        updateScoresheet(sc);    
    }
    public void btn8_Click()
    {
        sc.scoreArrow(8);
        updateScoresheet(sc);
    }
    public void btn7_Click()
    {
        sc.scoreArrow(7);
        updateScoresheet(sc);
    }
    public void btn6_Click()
    {
        sc.scoreArrow(6);
        updateScoresheet(sc);
    }
    public void btn5_Click()
    {
        sc.scoreArrow(5);
        updateScoresheet(sc);
    }
    public void btn4_Click()
    {
        sc.scoreArrow(4);
        updateScoresheet(sc);
    }
    public void btn3_Click()
    {
        sc.scoreArrow(3);
        updateScoresheet(sc);
    }
    public void btn2_Click()
    {
        sc.scoreArrow(2);
        updateScoresheet(sc);
    }
    public void btn1_Click()
    {
        sc.scoreArrow(1);
        updateScoresheet(sc);
    }
    public void btnM_Click()
    {
        sc.scoreArrow(0);
        updateScoresheet(sc);
    }
    
    /**
     * navigation button to reach the new archer screen
     */
    public void lgArcherNav()
    {
        theTabs.setSelectedIndex(1);
    }
    
    /**
     * An object of the GUI is created and used to call the window initialisation to begin
     * the creation of the GUI
     */
    static void main(String[] args)
    {
        SoftwareDevGUI sdg = new SoftwareDevGUI();
        sdg.initWindow();
    }
}

/*
 * ============================================================
 * PROJECT: evcPLUS - Mobile Money Transfer System
 * ============================================================
 * 
 * STUDENT NAME: Abdisamed Hashi Farah
 * STUDENT ID: C6240238
 * DATE: 2026-07-01
 * 
 * DESCRIPTION: This is a mobile money management application 
 *              that allows users to check balances, send money,
 *              purchase airtime, and manage bank accounts.
 * 
 * ============================================================
 */

import java.util.Date;
import java.util.Scanner;

/**
 * evcPLUS - Main class for mobile money operations
 * 
 * @author Abdisamed Hashi Farah
 * @version 2.0
 * @since 2026-07-01
 */
public class evcPLUS {
    
    // ============================================================
    // SECTION 1: SCANNER AND CONSTANT DECLARATIONS
    // ============================================================
    
    /** Scanner for reading user input */
    static Scanner userInput = new Scanner(System.in);
    
    /** System PIN for authentication */
    static final int SYSTEM_PIN = 5693;
    
    /** EVC Plus account balance */
    private static double evcBalance = 956.8;
    
    /** Bank account balance */
    private static double bankBalance = 2000.5;
    
    /** Maximum PIN attempts allowed */
    private static final int MAX_PIN_ATTEMPTS = 5;
    
    /** Card identification number */
    private static final int CARD_ID = 5566;
    
    /** Account number for bank */
    private static final int ACCOUNT_NUMBER = 555666;
    
    /** Reference number for transactions */
    private static final int REFERENCE_NUM = 2288;
    
    /** Current date and time for transaction records */
    private static final Date currentDateTime = new Date();

    // ============================================================
    // SECTION 2: MAIN METHOD - APPLICATION ENTRY POINT
    // ============================================================
    
    /**
     * Main method that starts the application
     * 
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {
        System.out.print(" Fadlan Geli USSD: ");
        String ussdCode = userInput.nextLine();

        // Verify USSD code
        if (!ussdCode.equals("*770#")) {
            System.out.println("USSD code waa khaldan.");
            return;
        }

        // Authenticate user
        if (authenticateUser()) {
            displayMainMenu();
        } else {
            System.out.println("PIN code waa khaldan.");
        }
    }

    // ============================================================
    // SECTION 3: AUTHENTICATION METHODS
    // ============================================================

    /**
     * Authenticates the user by verifying PIN
     * 
     * @return true if PIN is correct, false otherwise
     */
    public static boolean authenticateUser() {
        System.out.println("\n ===== EVCPLUS SYSTEM =====");
        System.out.println("Fadlan geli PIN-kaaga: ");
        
        for (int attempt = 0; attempt < MAX_PIN_ATTEMPTS; attempt++) {
            int enteredPin = userInput.nextInt();
            userInput.nextLine(); // Clear buffer
            
            if (enteredPin == SYSTEM_PIN) {
                System.out.println("PIN waa sax! \n");
                return true;
            }
            
            int remainingAttempts = MAX_PIN_ATTEMPTS - attempt - 1;
            if (remainingAttempts > 0) {
                System.out.println("PIN waa khaldan. Waxaad haysataa " + 
                                  remainingAttempts + " isku day ah.");
            }
        }
        return false;
    }

    // ============================================================
    // SECTION 4: MAIN MENU DISPLAY
    // ============================================================

    /**
     * Displays the main menu and handles user selections
     */
    public static void displayMainMenu() {
        System.out.println("\n ===== MENU QAAD ===== ");
        System.out.println("1: Itus haraagaaga");
        System.out.println("2: Kaarka hadalka");
        System.out.println("3: Bixi biilka");
        System.out.println("4: Wareeji lacag");
        System.out.println("5: Warbixin kooban");
        System.out.println("6: Salaam Bank");
        System.out.println("7: Maaraynta");
        System.out.println("8: Bill Payment");
        System.out.print("Fadlan dooro (1-8): ");
        
        int menuChoice = userInput.nextInt();
        userInput.nextLine();

        switch (menuChoice) {
            case 1: checkBalance(); break;
            case 2: airtimeServices(); break;
            case 3: payBill(); break;
            case 4: transferMoney(); break;
            case 5: viewSummary(); break;
            case 6: salaamBankServices(); break;
            case 7: managementServices(); break;
            case 8: billPaymentService(); break;
            default: System.out.println("Doorasho khaldan.");
        }
    }

    // ============================================================
    // SECTION 5: BALANCE CHECKING
    // ============================================================

    /**
     * Displays the current EVC Plus balance
     */
    private static void checkBalance() {
        System.out.println("\n ===== HARAAGAAGA ===== ");
        System.out.println("EVC PLUS Balance: $" + evcBalance);
        System.out.println("Waqtiga: " + currentDateTime);
    }

    // ============================================================
    // SECTION 6: AIRTIME SERVICES
    // ============================================================

    /**
     * Manages airtime services including purchases and transfers
     */
    private static void airtimeServices() {
        System.out.println("\n ===== KAARKA HADALKA ===== ");
        System.out.println("1: Ku shubo Airtime");
        System.out.println("2: Ugu shub qof kale");
        System.out.println("3: Internet Packages");
        System.out.print("Dooro adeega: ");
        
        String serviceChoice = userInput.nextLine();
        
        switch (serviceChoice) {
            case "1": purchaseAirtime(); break;
            case "2": transferAirtime(); break;
            case "3": internetPackages(); break;
            default: System.out.println("Doorasho khaldan");
        }
    }

    /**
     * Purchases airtime for the current user
     */
    private static void purchaseAirtime() {
        System.out.print("Geli lacagta aad rabto: $");
        double amount = userInput.nextDouble();
        userInput.nextLine();
        
        if (amount > 0 && amount <= evcBalance) {
            System.out.print("Ma hubtaa? (1.Haa / 2.Maya): ");
            String confirm = userInput.nextLine();
            
            if (confirm.equals("1")) {
                evcBalance -= amount;
                System.out.println("Waxaad ku shubatay $" + amount);
                System.out.println("Haraagaaga: $" + evcBalance);
                System.out.println("Taariikhda: " + currentDateTime);
            } else {
                System.out.println("Hawlgalka waa la joojiyay.");
            }
        } else {
            System.out.println("Haraaga kuguma filna.");
        }
    }

    /**
     * Transfers airtime to another user
     */
    private static void transferAirtime() {
        System.out.print("Geli numberka: ");
        String phoneNumber = userInput.nextLine();
        System.out.print("Geli lacagta: $");
        double amount = userInput.nextDouble();
        userInput.nextLine();
        
        if (amount > 0 && amount <= evcBalance) {
            System.out.print("Ma hubtaa inaad $" + amount + " u dirtid " + phoneNumber + "? (1.Haa / 2.Maya): ");
            String confirm = userInput.nextLine();
            
            if (confirm.equals("1")) {
                evcBalance -= amount;
                System.out.println("Waxaad u dirtay $" + amount + " " + phoneNumber);
                System.out.println("Haraagaaga: $" + evcBalance);
                System.out.println("Taariikhda: " + currentDateTime);
            } else {
                System.out.println("Hawlgalka waa la joojiyay.");
            }
        } else {
            System.out.println("Haraaga kuguma filna.");
        }
    }

    /**
     * Handles internet package purchases
     */
    private static void internetPackages() {
        System.out.println("\n ===== INTERNET PACKAGES ===== ");
        System.out.println("1: Daily Package - $1");
        System.out.println("2: Weekly Package - $5");
        System.out.println("3: Monthly Package - $25");
        System.out.print("Dooro package: ");
        
        String packageChoice = userInput.nextLine();
        int packageCost = 0;
        
        switch (packageChoice) {
            case "1": packageCost = 1; break;
            case "2": packageCost = 5; break;
            case "3": packageCost = 25; break;
            default: 
                System.out.println("Doorasho khaldan.");
                return;
        }

        if (packageCost <= evcBalance) {
            System.out.print("Ma hubtaa? (1.Haa / 2.Maya): ");
            String confirm = userInput.nextLine();
            
            if (confirm.equals("1")) {
                evcBalance -= packageCost;
                System.out.println("Package waa la iibsaday!");
                System.out.println("Lacagta la jaray: $" + packageCost);
                System.out.println("Haraagaaga: $" + evcBalance);
            }
        } else {
            System.out.println("Haraaga kuguma filna.");
        }
    }

    // ============================================================
    // SECTION 7: SALAAM BANK SERVICES
    // ============================================================

    /**
     * Provides Salaam Bank services
     */
    private static void salaamBankServices() {
        System.out.println("\n ===== SALAAM BANK ===== ");
        System.out.println("1: Itus haraaga Bankiga");
        System.out.println("2: Lacag dhigasho (EVC -> Bank)");
        System.out.println("3: Lacag qaadasho (Bank -> EVC)");
        System.out.println("4: Ka wareeji evcpluska");
        System.out.println("5: Dib unoqo");
        System.out.print("Dooro adeega: ");
        
        int bankChoice = userInput.nextInt();
        userInput.nextLine();

        switch (bankChoice) {
            case 1:
                System.out.println("Account Number: " + ACCOUNT_NUMBER);
                System.out.println("Bank Balance: $" + bankBalance);
                break;
            case 2: depositToBank(); break;
            case 3: withdrawFromBank(); break;
            case 4: transferFromBankToEVC(); break;
            case 5: displayMainMenu(); break;
            default: System.out.println("Doorasho khaldan.");
        }
    }

    /**
     * Deposits money from EVC to Bank
     */
    private static void depositToBank() {
        System.out.print("Geli lacagta: $");
        double amount = userInput.nextDouble();
        userInput.nextLine();
        
        if (amount > 0 && amount <= evcBalance) {
            bankBalance += amount;
            evcBalance -= amount;
            System.out.println("Waxaad dhigatay $" + amount + " Bankiga.");
            System.out.println("Bank Balance: $" + bankBalance);
            System.out.println("EVC Balance: $" + evcBalance);
        } else {
            System.out.println("Haraaga EVC kuguma filna.");
        }
    }

    /**
     * Withdraws money from Bank to EVC
     */
    private static void withdrawFromBank() {
        System.out.print("Geli lacagta: $");
        double amount = userInput.nextDouble();
        userInput.nextLine();
        
        if (amount > 0 && amount <= bankBalance) {
            bankBalance -= amount;
            evcBalance += amount;
            System.out.println("Waxaad kala baxday $" + amount);
            System.out.println("Bank Balance: $" + bankBalance);
            System.out.println("EVC Balance: $" + evcBalance);
        } else {
            System.out.println("Haraaga Bankiga kuguma filna.");
        }
    }

    /**
     * Transfers money from Bank to EVC
     */
    private static void transferFromBankToEVC() {
        System.out.print("Geli Account Number: ");
        int account = userInput.nextInt();
        userInput.nextLine();
        
        if (account != ACCOUNT_NUMBER) {
            System.out.println("Account Number waa khaldan.");
            return;
        }
        
        System.out.print("Geli lacagta: $");
        double amount = userInput.nextDouble();
        userInput.nextLine();
        
        if (amount > 0 && amount <= bankBalance) {
            System.out.print("Ma hubtaa? (1.Haa / 2.Maya): ");
            String confirm = userInput.nextLine();
            
            if (confirm.equals("1")) {
                bankBalance -= amount;
                System.out.println("Waxaad u wareejisay $" + amount + " evcpluska.");
                System.out.println("Taariikhda: " + currentDateTime);
                System.out.println("Bank Balance: $" + bankBalance);
            } else {
                System.out.println("Hawlgalka waa la joojiyay.");
            }
        } else {
            System.out.println("Haraaga Bankiga kuguma filna.");
        }
    }

    // ============================================================
    // SECTION 8: MONEY TRANSFER SERVICES
    // ============================================================

    /**
     * Transfers money to another EVC user
     */
    private static void transferMoney() {
        System.out.print("Geli numberka: ");
        String phoneNumber = userInput.nextLine();
        System.out.print("Geli lacagta: $");
        double amount = userInput.nextDouble();
        userInput.nextLine();

        if (amount > 0 && amount <= evcBalance) {
            evcBalance -= amount;
            System.out.println("Waxaad u wareejisay $" + amount + " " + phoneNumber);
            System.out.println("Taariikhda: " + currentDateTime);
            System.out.println("Haraagaaga: $" + evcBalance);
        } else {
            System.out.println("Haraaga kuguma filna.");
        }
    }

    /**
     * Handles bank to account transfer
     */
    private static void transferFromBankToAccount() {
        System.out.print("Geli Account Number: ");
        int account = userInput.nextInt();
        userInput.nextLine();

        if (account != ACCOUNT_NUMBER) {
            System.out.println("Account Number waa khaldan.");
            return;
        }

        System.out.print("Geli lacagta: $");
        double amount = userInput.nextDouble();
        userInput.nextLine();

        if (amount > 0 && amount <= bankBalance) {
            System.out.print("Ma hubtaa? (1.Haa / 2.Maya): ");
            String confirm = userInput.nextLine();

            if (confirm.equals("1")) {
                bankBalance -= amount;
                System.out.println("Waxaad u wareejisay $" + amount + " Account-ka.");
                System.out.println("Taariikhda: " + currentDateTime);
                System.out.println("Haraaga Bankiga: $" + bankBalance);
            } else {
                System.out.println("Hawlgalka waa la joojiyay.");
            }
        } else {
            System.out.println("Haraaga Bankiga kuguma filna.");
        }
    }

    // ============================================================
    // SECTION 9: BILL PAYMENT SERVICES
    // ============================================================

    /**
     * Handles bill payment
     */
    private static void payBill() {
        System.out.println("\n ===== BIXI BIIL ===== ");
        System.out.println("Adeeggan wali waa la horumarinayaa...");
        System.out.println("Fadlan sugno waqti yar.");
    }

    /**
     * Handles bill payment with reference
     */
    private static void billPaymentService() {
        System.out.println("\n ===== BILL PAYMENT ===== ");
        System.out.print("Geli Reference Number: ");
        int ref = userInput.nextInt();
        userInput.nextLine();

        if (ref == REFERENCE_NUM) {
            System.out.println("Reference Number waa sax.");
            System.out.println("Bill payment waa la fuliyay.");
        } else {
            System.out.println("Reference Number waa khaldan.");
        }
    }

    // ============================================================
    // SECTION 10: TRANSACTION VERIFICATION
    // ============================================================

    /**
     * Verifies transaction using reference number
     */
    private static void verifyTransaction() {
        System.out.print("Geli Reference Number: ");
        int ref = userInput.nextInt();
        userInput.nextLine();

        if (ref == REFERENCE_NUM) {
            System.out.println("Wareejinta waa lagu guulaystay.");
        } else {
            System.out.println("Reference Number lama helin.");
        }
    }

    // ============================================================
    // SECTION 11: BANK MANAGEMENT
    // ============================================================

    /**
     * Manages bank operations
     */
    private static void manageBankServices() {
        System.out.print("Geli PIN-ka Bankiga: ");
        int pin = userInput.nextInt();
        userInput.nextLine();

        if (pin != SYSTEM_PIN) {
            System.out.println("PIN waa khaldan.");
            return;
        }

        System.out.print("Geli PIN cusub: ");
        int newPin = userInput.nextInt();

        System.out.print("Ku celi PIN-ka cusub: ");
        int confirmPin = userInput.nextInt();

        if (newPin == confirmPin) {
            System.out.println("PIN-ka Bankiga waa la beddelay.");
        } else {
            System.out.println("PIN-yadu isma waafaqaan.");
        }
    }

    // ============================================================
    // SECTION 12: WITHDRAWAL SERVICES
    // ============================================================

    /**
     * Handles cash withdrawal from bank
     */
    private static void withdrawCash() {
        System.out.print("Geli lacagta: $");
        double amount = userInput.nextDouble();
        userInput.nextLine();

        if (amount > 0 && amount <= bankBalance) {
            bankBalance -= amount;
            System.out.println("Waxaad kala baxday $" + amount);
            System.out.println("Taariikhda: " + currentDateTime);
            System.out.println("Haraaga Bankiga: $" + bankBalance);
        } else {
            System.out.println("Haraaga Bankiga kuguma filna.");
        }
    }

    // ============================================================
    // SECTION 13: SUMMARY AND MANAGEMENT
    // ============================================================

    /**
     * Displays transaction summary
     */
    private static void viewSummary() {
        System.out.println("\n ===== WARBIXIN KOOBAN ===== ");
        System.out.println("1. Hawlgalkii ugu dambeeyay");
        System.out.println("2. Saddexdii hawlgal ee ugu dambeeyay");
        System.out.print("Dooro: ");
        
        int choice = userInput.nextInt();
        userInput.nextLine();

        switch (choice) {
            case 1:
                System.out.println("Hawlgalkii ugu dambeeyay: Airtime Purchase");
                System.out.println("Waqtiga: " + currentDateTime);
                break;
            case 2:
                System.out.println("1. Airtime Purchase - $" + 5);
                System.out.println("2. Balance Check");
                System.out.println("3. Money Transfer");
                break;
            default:
                System.out.println("Doorasho khaldan.");
        }
    }

    /**
     * Provides management services
     */
    private static void managementServices() {
        System.out.println("\n ===== MAARAYNTA ===== ");
        System.out.println("1. Beddel PIN");
        System.out.println("2. Beddel Luqadda");
        System.out.println("3. Manage Bank Services");
        System.out.print("Dooro: ");
        
        int choice = userInput.nextInt();
        userInput.nextLine();

        switch (choice) {
            case 1: manageBankServices(); break;
            case 2: System.out.println("Luqadda waa la beddelay."); break;
            case 3: manageBankServices(); break;
            default: System.out.println("Doorasho khaldan.");
        }
    }
}

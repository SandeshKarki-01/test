
/**
 * Write a description of class AushadhiPasal here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class AushadhiPasal
{
    public static void main(String[]args){
        String med1Eng = "Flexon";        // declaration of variable
        String med1Nep = "फ्लेक्सन";
        double price1 = 5.0;
        int stock1 = 120;
        String pres1 = "No";

        String med2Eng = "Ciprofloxacin";  // declaration of variable
        String med2Nep = "सिप्रोफ्लोक्सासिन ";
        double price2 = 10.0;
        int stock2 = 80;
        String pres2 = "Yes";

        String med3Eng = "Cough Syrup";  // declaration of variable
        String med3Nep = "कफ सिरप";
        double price3 = 6.0;
        int stock3 = 150;
        String pres3 = "No";

        
        System.out.println("---------------------------------------------------------");
        System.out.println("Medicine Name (Nepali Name)\t| Price(NPR)\t| Stock\t| Prescription"); //\t use of step sequence
        System.out.println("---------------------------------------------------------");

        
        System.out.println(med1Eng + " (" + med1Nep + ")\t\t| " + price1 + "\t\t| " + stock1 + "\t| " + pres1);
        System.out.println(med2Eng + " (" + med2Nep + ")\t| " + price2 + "\t\t| " + stock2 + "\t| " + pres2);
        System.out.println(med3Eng + " (" + med3Nep + ")\t\t| " + price3 + "\t\t| " + stock3 + "\t| " + pres3);

        
        System.out.println("----------------------------------------------------------");
        System.out.println("\t\tEND OF INVENTORY REPORT");                                    
        System.out.println("---------------------------------------------------------");  
    }
}
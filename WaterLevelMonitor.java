
/**
 * Write a description of class WaterLevelMonitor here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class WaterLevelMonitor
{
    public static void main(String[]args){
        int waterlevel=950; //decleration of variable and value
        System.out.println("The Current Water Level"+waterlevel+"L");
        String message=(waterlevel>=1000)? //using ternary operator
        "warning waterlevel have reached 1000 or more!":"status:normal";
        System.out.println(message);

        
    }
}
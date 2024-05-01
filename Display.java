import java.text.SimpleDateFormat;
import java.util.Date;

public class Display {
    private String currentText;
    
    public void show(String text) {
        this.currentText = text;
        System.out.println(text);
    }
    
    public void displayTime() {
        SimpleDateFormat sdf = new SimpleDateFormat("HH:mm:ss");
        String time = sdf.format(new Date());
        show("Current Time: " + time);
    }
    
    public void displayAlarmTime(String time) {
        show("Alarm Set: " + time);
    }
    
    public void clearDisplay() {
        currentText = "";
        System.out.println("\033[H\033[2J"); // Clear console
    }
    
    public String getCurrentText() {
        return currentText;
    }
    
    public void showNotification(String message) {
        show("[NOTIFICATION] " + message);
    }
}

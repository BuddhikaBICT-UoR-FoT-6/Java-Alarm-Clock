public class UI {
    private Display display;
    
    public UI() {
        this.display = new Display();
    }
    
    public void displayTime() {
        display.displayTime();
    }
    
    public void showMainMenu() {
        display.show("\n===== ALARM CLOCK MENU =====");
        display.show("1. Set Alarm");
        display.show("2. View Alarms");
        display.show("3. Stop Alarm");
        display.show("4. Snooze");
        display.show("5. Settings");
        display.show("6. Exit");
        display.show("===========================");
    }
    
    public void showAlarmStatus(String status) {
        display.showNotification("Alarm Status: " + status);
    }
    
    public void showError(String error) {
        display.show("[ERROR] " + error);
    }
    
    public void refresh() {
        display.clearDisplay();
        displayTime();
    }
}
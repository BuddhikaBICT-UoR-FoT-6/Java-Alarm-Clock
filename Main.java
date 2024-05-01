public class Main {
    public static void main(String[] args) {
        System.out.println("Alarm Clock Started");
        
        AlarmClock clock = new AlarmClock();
        Display display = new Display();
        
        // Set up UI
        UI ui = new UI();
        ui.displayTime();
        
        // Create and set alarms
        clock.setAlarm("07:00");
        clock.setAlarm("14:30");
        
        // Display current alarms
        System.out.println("Active Alarms:");
        for (Alarm alarm : clock.getAlarms()) {
            System.out.println("  - " + alarm.getTimeString());
        }
        
        // Keep the program running
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        clock.stop();
        System.out.println("Application Terminated");
    }
}

import java.util.*;
import java.io.Serializable;

public class Schedule implements Serializable {
    private static final long serialVersionUID = 1L;
    private List<Alarm> alarms = new ArrayList<>();
    private Map<String, String> weeklySchedule = new HashMap<>();
    
    public Schedule() {
        initializeWeeklySchedule();
    }
    
    private void initializeWeeklySchedule() {
        String[] days = {"Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"};
        for (String day : days) {
            weeklySchedule.put(day, "");
        }
    }
    
    public void addAlarm(Alarm alarm) {
        alarms.add(alarm);
    }
    
    public void removeAlarm(int index) {
        if (index >= 0 && index < alarms.size()) {
            alarms.remove(index);
        }
    }
    
    public List<Alarm> getAlarms() {
        return new ArrayList<>(alarms);
    }
    
    public void setDaySchedule(String day, String schedule) {
        weeklySchedule.put(day, schedule);
    }
    
    public String getDaySchedule(String day) {
        return weeklySchedule.get(day);
    }
    
    public int getTotalAlarms() {
        return alarms.size();
    }
}

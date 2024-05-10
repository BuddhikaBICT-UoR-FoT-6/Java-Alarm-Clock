import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.Date;

public class TimeUtil {
    private static final DateTimeFormatter TIME_FORMATTER = DateTimeFormatter.ofPattern("HH:mm:ss");
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    
    public static String getCurrentTime() {
        return LocalDateTime.now().format(TIME_FORMATTER);
    }
    
    public static String getCurrentDate() {
        return LocalDate.now().format(DATE_FORMATTER);
    }
    
    public static long getTimestamp() {
        return System.currentTimeMillis();
    }
    
    public static int getHour() {
        return LocalDateTime.now().getHour();
    }
    
    public static int getMinute() {
        return LocalDateTime.now().getMinute();
    }
    
    public static int getSecond() {
        return LocalDateTime.now().getSecond();
    }
    
    public static String formatTime(long milliseconds) {
        long seconds = milliseconds / 1000;
        return String.format("%02d:%02d:%02d", seconds / 3600, (seconds % 3600) / 60, seconds % 60);
    }
}
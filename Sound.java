import javax.sound.sampled.*;
import java.io.File;

public class Sound {
    public static void playAlarm() {
        System.out.println("Beep! Beep!");
        playBeep(1000, 500);
    }
    
    public static void playBeep(int frequency, int duration) {
        try {
            byte[] buf = new byte[1];
            AudioFormat af = new AudioFormat(44100, 8, 1, true, false);
            SourceDataLine sdl = AudioSystem.getSourceDataLine(af);
            sdl.open(af);
            sdl.start();
            
            for (int i = 0; i < 44100 * duration / 1000; i++) {
                double angle = i / (44100.0 / frequency) * 2.0 * Math.PI;
                buf[0] = (byte)(Math.sin(angle) * 127.0);
                sdl.write(buf, 0, 1);
            }
            
            sdl.drain();
            sdl.close();
        } catch (Exception e) {
            System.out.println("Could not play sound: " + e.getMessage());
        }
    }
    
    public static void playSilence(int duration) {
        try {
            Thread.sleep(duration);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
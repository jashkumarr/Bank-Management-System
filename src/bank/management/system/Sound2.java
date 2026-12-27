package bank.management.system;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import java.net.URL;

public class Sound2 {

    public static void withDrawlSound() {

        URL url = ClassLoader.getSystemResource("sound/atmSound.wav");
        if (url == null) {
            System.out.println("Class not Found(url)");
            return;
        }

        try {
            AudioInputStream inputStream = AudioSystem.getAudioInputStream(url);

            Clip clip = AudioSystem.getClip();
            clip.open(inputStream);

            clip.start();
            Thread.sleep(10000); //1000=1sec
            clip.close();
            inputStream.close();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }


    }

}

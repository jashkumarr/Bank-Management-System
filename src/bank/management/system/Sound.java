
package bank.management.system;

import javax.sound.sampled.*;
import java.net.URL;
import java.util.concurrent.CountDownLatch;

public class Sound {

    public static void playWithdrawalSound() {

        try {

            URL soundURL = ClassLoader.getSystemResource("sound/atmSound.wav");

            if (soundURL == null) {
                System.out.println("Sound file not found!");
                return;
            }

            AudioInputStream audioStream = AudioSystem.getAudioInputStream(soundURL);

            Clip clip = AudioSystem.getClip();

            clip.open(audioStream);

            CountDownLatch latch = new CountDownLatch(1);

            clip.addLineListener(event -> {
                if (event.getType() == LineEvent.Type.STOP) {
                    latch.countDown();
                }

            });


            clip.start();

            // Wait until audio completely finishes
            latch.await();

            clip.close();
            audioStream.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}

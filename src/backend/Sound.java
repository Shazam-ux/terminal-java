package backend;

import javax.sound.sampled.*;
import java.io.File;

public class Sound {
    public static void tocar(String caminho) {
        try {
            File bazinga = new File(caminho);
            if (!bazinga.exists()) {
                System.out.println("Arquivo não encontrado!");
                return;
            }

            AudioInputStream audioStream = AudioSystem.getAudioInputStream(bazinga);
            Clip clip = AudioSystem.getClip();

            clip.open(audioStream);
            clip.start();

            Thread.sleep(550);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

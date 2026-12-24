import java.io.File;
import java.io.IOException;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.UnsupportedAudioFileException;


public static void main(String[] args) {

  
    String filePath = "src\\VØJ, Narvent - Memory Reboot.wav";
    File file = new File(filePath);

    try (Scanner scanner = new Scanner(System.in);
      AudioInputStream audioStream = AudioSystem.getAudioInputStream(file)) {

        Clip clip = AudioSystem.getClip();
      clip.open(audioStream);
catch(FileNotFoundException){
  System.out.println("Could not locate file ");
  
}
    } catch (UnsupportedAudioFileException e) {
        System.out.println("Audio file is not supported");
      catch(LineUnavailableException e){
      System.out.println("Unable to access audio resource.");
      }

    } catch (IOException e) {
        System.out.println("Something went wrong");
    }
finally {
  System.out.println("Goodbye!");
}
}

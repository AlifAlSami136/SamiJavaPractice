import java.io.File;
import java.io.IOException;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.UnsupportedAudioFileException;

public class AudioPlayer{

public static void main(String[] args) {

  
    String filePath = "src\\VØJ, Narvent - Memory Reboot.wav";
    File file = new File(filePath);

    try (Scanner scanner = new Scanner(System.in);
      AudioInputStream audioStream = AudioSystem.getAudioInputStream(file)) {

        Clip clip = AudioSystem.getClip();
      clip.open(audioStream);

     String response = " ";

      while(!respone.equals("Q")){

        System.out.println("P = PLAY");
          System.out.println("Q = QUIT");
          System.out.println("R = RESET");
          System.out.println("S = STOP");
      respone = scanner.next().toUpperCase();
      }


switch(respone) {

case "P"-> clip.start();
  case "Q"-> clip.quit();
  case "R"-> clip.setMicrosecondPosition(0);
  case "S"-> clip.stop();
    default -> System.out.println("Invalid choice");
    
}
      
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
}

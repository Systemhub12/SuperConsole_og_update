import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.swing.*;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.nio.file.FileSystem;
import java.nio.file.FileSystems;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Scanner;

public class Main {
   private double version = 1.0;
    private LinkedList<String> save_commands = new LinkedList<>();
  private static LinkedList<String> name_color = new LinkedList<>();
  private static LinkedList<String> ansi_colors = new LinkedList<>();
   private FileSystem get = FileSystems.getDefault();
  private Thread thread = new Thread(this::run);
    private void run() {
        try {
            System.out.println(ansi_colors.get(6) +"Welcome to SuperConsole");
            System.out.println("You can also use my telegram bot:https://t.me/FWCAi_bot");
            while(true) {
                Scanner scanner = new Scanner(System.in);
                String str = scanner.nextLine();

                save_commands.add(str);
                switch (str) {
                    case "help" -> {
                        System.out.println("c PATH_FOR_FILE-create file in the path\nlater_on_stop:YOUR_SECONDS\nlater_on_stop:-singYOUR_SECONDS\ncolor:YOUR_COLOR");
                    }

                    case "NanoStart"->{
                        System.out.println("NanoSecondStart:"+System.nanoTime());
                        System.out.println("MilliSecondStart:"+System.nanoTime()/1000000);
                        System.out.println("SecondsStart:"+System.nanoTime()/1000000000);
                    }

                    case "c pather_democrat>logger"->{
                        JFileChooser chose = new JFileChooser();
                        chose.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
                        chose.showDialog(null,"Export");

                     File file_crt = new File(chose.getSelectedFile()+"/logger.txt").getAbsoluteFile();
                        BufferedWriter write_io = new BufferedWriter(new FileWriter(file_crt));
                       write_io.write(String.valueOf(save_commands).replace('[',' ').replace(']',' '));
                        write_io.close();
                        file_crt.createNewFile();

                    }

                    case "stop" -> {
                        System.exit(0);
                    }

                    case "info_all"->{
                        System.out.println(info_microphone()+"\n"+System.getProperty("os.name")+"\n"+System.getProperty("user.name")+"\n"+System.getProperty("os.version")+"\nversion of the app:"+version);
                    }
                    default -> {
                        if (str.startsWith("later_on_stop:")) {
                            try {
                                int setter = Integer.parseInt(str.substring(14));
                                System.out.println("Seconds set:" + setter);
                                for (int i = setter; i >= 0; i--) {
                                    Thread.sleep(1000);
                                    System.out.println(i);
                                }
                                System.out.println("Your time is over!");
                            } catch (Exception err) {
                                System.out.println("Your number is:" + str.substring(14) + "\nis not valid or error for create time\n" + err.getMessage());
                            }
                        } else if (str.startsWith("later_on_stop_-sing")) {
                            try {
                                long setter = Integer.parseInt(str.substring(19).trim());
                                System.out.println("Seconds set:" + setter);
                                for (long i = setter; i >= 0; i--) {
                                    Thread.sleep(1000);
                                    System.out.println(i);
                                }
                                System.out.println("Your time is over!");
                                audio_sing(new File(get.getPath("src", "User_files", "sound1_tick.wav").toString()).getAbsoluteFile(), 6);
                            } catch (Exception err) {
                                System.out.println("Your number is:" + str.substring(19) + "\nis not valid or error for create time\n" + err.getMessage());
                            }
                        } else if (str.startsWith("color:")) {
                            String ascil = str.substring(6).trim().toLowerCase();
                          switch (ascil){
                              case "blue"->{System.out.println(ansi_colors.get(4)+"Color was update");}
                              case "red"->{System.out.println(ansi_colors.get(1)+"Color was update");}
                              case "blue_sea"->{System.out.println(ansi_colors.get(6)+"Color was update");}
                              case "green"->{System.out.println(ansi_colors.get(2)+"Color was update");}
                             case "black"->{System.out.println(ansi_colors.get(0)+"Color was update");}
                             case "purple"->{System.out.println(ansi_colors.get(5)+"Color was update");}
                              case "white"->{System.out.println(ansi_colors.get(7)+"Color was update");}
                             case "yellow"->{System.out.println(ansi_colors.get(3)+"Color was update");}

                              default -> {
                                  System.out.println("all colors:");
                                  for (String color_name:name_color) System.out.println(color_name);
                              }
                          }
                        } else if (str.startsWith("con:")) {
                            String text = str.replaceAll("con:","");
                            System.out.println(text);
                        } else if (str.equals("EarthDoom")) {
                            System.out.println("EarthDoom is cool,download his!");
                        }
                    }
                }
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private void audio_sing(File sing_of_file,int looped){
        try {
            AudioInputStream stream = AudioSystem.getAudioInputStream(sing_of_file);
            Clip clip = AudioSystem.getClip();
            clip.open(stream);
            clip.loop(looped);
            clip.start();
        } catch (Exception e) {
            System.out.println("Not found sing...\n"+e.getMessage());
        }
    }

    public String info_microphone(){
        return Arrays.toString(AudioSystem.getMixerInfo());
    }

    public static void main(String[] args) {
        name_color.add("black");
        name_color.add("red");
        name_color.add("green");
        name_color.add("yellow");
        name_color.add("blue");
        name_color.add("purple");
        name_color.add("blue_sea");
        name_color.add("white");

        ansi_colors.add("\u001B[30m\n");//black
        ansi_colors.add("\u001B[31m");//red
        ansi_colors.add("\u001B[32m");//green
        ansi_colors.add("\u001B[33m");//yellow
        ansi_colors.add("\u001B[34m");//blue
        ansi_colors.add("\u001B[35m");//purple
        ansi_colors.add("\u001B[36m");//blue_sea
        ansi_colors.add("\u001B[37m");//white

        new Main().thread.start();
    }
}
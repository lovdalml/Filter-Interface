import javax.swing.*;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.StringTokenizer;
import static java.nio.file.StandardOpenOption.CREATE;


public class Shortlister {

   public static void main(String[] args) {
      // Create a file chooser dialog
      JFileChooser chooser = new JFileChooser();
      File selectedFile;
      StringTokenizer tokenizer;
      String rec = "";
      String word = "";
      ShortwordFilter filter = new ShortwordFilter();



      try {
         File workingDirectory = new File(System.getProperty("user.dir"));

         chooser.setCurrentDirectory(workingDirectory);

         if (chooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
            selectedFile = chooser.getSelectedFile();
            Path file = selectedFile.toPath();

            InputStream in =
                    new BufferedInputStream(Files.newInputStream(file, CREATE));
            BufferedReader reader =
                    new BufferedReader(new InputStreamReader(in));

            int line = 0;
            while (reader.ready()) {
               rec = reader.readLine();
               line++;
               tokenizer = new StringTokenizer(rec);

               while (tokenizer.hasMoreTokens()) {
                  word = tokenizer.nextToken();

                  if (filter.accept(word)) {
                     System.out.println(word);
                  }
               }
            }
            reader.close();
            System.out.println("\n Data has been read");
         } else {
            System.out.println("No file selected");

         }
      } catch (IOException e) {
         System.out.println("Problem with file input: " + e.getMessage());
      }
   }
}
 import javax.swing.*;

 import Unit_1.Graphics.UseFont;

 import java.awt.*;
 import java.io.IOException;
 import java.io.InputStream;
 import java.nio.charset.StandardCharsets;
 import java.nio.file.Files;
 import java.nio.file.Path;
 import java.nio.file.Paths;

 public class LyricsOfBeliever {
     public static void main(String[] args) {
         SwingUtilities.invokeLater(() -> {
             JFrame frame = new JFrame("Java Programs");
             frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
             frame.setSize(1200, 1000);
             frame.setLocationRelativeTo(null);
             frame.setResizable(true);

             String text = loadResourceText("lyrics.txt");

             JTextArea textArea = new JTextArea(text);
             textArea.setEditable(false);
             textArea.setLineWrap(true);
             textArea.setWrapStyleWord(true);
             textArea.setMargin(new Insets(10, 10, 10, 10));

             Font font = new Font("Vladimir Script", Font.PLAIN, 50);
             if (!isFontAvailable(font.getFamily())) {
                 font = new Font(Font.SANS_SERIF, Font.PLAIN, 50);
             }
             textArea.setFont(font);

             JScrollPane scrollPane = new JScrollPane(textArea,
                     JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
                     JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

             frame.add(scrollPane, BorderLayout.CENTER);
             frame.setVisible(true);
         });
     }

     private static String loadResourceText(String fileName) {
         // 1) Try several classpath locations
         String[] classpathCandidates = {
                 "/" + fileName,                        // /lyrics.txt
                 fileName,                              // package-relative (Unit_1.Graphics/lyrics.txt)
                 "/Unit_1/Graphics/" + fileName,        // /Unit_1/Graphics/lyrics.txt
                 "/Unit_1/Graphics/resources/" + fileName // /Unit_1/Graphics/resources/lyrics.txt
         };

         for (String candidate : classpathCandidates) {
             try (InputStream in = UseFont.class.getResourceAsStream(candidate)) {
                 if (in != null) {
                     return new String(in.readAllBytes(), StandardCharsets.UTF_8);
                 }
             } catch (IOException ignored) { }
         }

         // 2) Try common filesystem fallbacks (project root)
         Path[] fileCandidates = new Path[] {
                 Paths.get("src", "main", "resources", fileName),
                 Paths.get("src", "resources", fileName),
                 Paths.get("src", "Unit_1", "Graphics", "resources", fileName),
                 Paths.get("src", "Unit_1.Graphics", "resources", fileName), // in case folder name contains a dot
                 Paths.get(fileName) // working directory
         };

         for (Path p : fileCandidates) {
             try {
                 if (Files.exists(p)) {
                     return Files.readString(p, StandardCharsets.UTF_8);
                 }
             } catch (IOException ignored) { }
         }

         return "Failed to load `/" + fileName + "`. Put the file in one of:\n"
                 + "`src/main/resources/" + fileName + "`\n"
                 + "`src/resources/" + fileName + "`\n"
                 + "`src/Unit_1/Graphics/resources/" + fileName + "`\n"
                 + "or next to the class package: `src/.../Unit_1/Graphics/" + fileName + "`.";
     }

     private static boolean isFontAvailable(String name) {
         for (String f : GraphicsEnvironment.getLocalGraphicsEnvironment().getAvailableFontFamilyNames()) {
             if (f.equalsIgnoreCase(name)) return true;
         }
         return false;
     }
 }

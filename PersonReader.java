import javax.swing.*;
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.*;

public class PersonReader
{
    public static void main(String[] args) throws IOException
    {
        JFileChooser chooser = new JFileChooser();

        if (chooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION)
        {
            Path file = chooser.getSelectedFile().toPath();
            BufferedReader reader = Files.newBufferedReader(file);

            System.out.printf("%-8s %-12s %-12s %-6s %-5s%n",
                    "ID#", "Firstname", "Lastname", "Title", "YOB");
            System.out.println("==============================================");

            String line;
            while ((line = reader.readLine()) != null)
            {
                String[] parts = line.split(",");

                System.out.printf("%-8s %-12s %-12s %-6s %-5s%n",
                        parts[0].trim(),
                        parts[1].trim(),
                        parts[2].trim(),
                        parts[3].trim(),
                        parts[4].trim());
            }

            reader.close();
        }
    }
}


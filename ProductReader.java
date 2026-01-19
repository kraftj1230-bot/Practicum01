import javax.swing.*;
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.*;

public class ProductReader
{
    public static void main(String[] args) throws IOException
    {
        JFileChooser chooser = new JFileChooser();

        if (chooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION)
        {
            Path file = chooser.getSelectedFile().toPath();
            BufferedReader reader = Files.newBufferedReader(file);

            System.out.printf("%-8s %-12s %-25s %-8s%n",
                    "ID#", "Name", "Description", "Cost");
            System.out.println("======================================================");

            String line;
            while ((line = reader.readLine()) != null)
            {
                String[] p = line.split(",");

                System.out.printf("%-8s %-12s %-25s $%-8s%n",
                        p[0].trim(),
                        p[1].trim(),
                        p[2].trim(),
                        p[3].trim());
            }

            reader.close();
        }
    }
}


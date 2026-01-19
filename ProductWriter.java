import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.Scanner;

public class ProductWriter
{
    public static void main(String[] args) throws IOException
    {
        Scanner in = new Scanner(System.in);
        ArrayList<String> products = new ArrayList<>();
        boolean done = false;

        while (!done)
        {
            String id = SafeInput.getNonZeroLenString(in, "Enter Product ID");
            String name = SafeInput.getNonZeroLenString(in, "Enter Name");
            String desc = SafeInput.getNonZeroLenString(in, "Enter Description");
            double cost = SafeInput.getDouble(in, "Enter Cost");

            products.add(String.format("%s, %s, %s, %.1f",
                    id, name, desc, cost));

            done = !SafeInput.getYNConfirm(in, "Add another product?");
        }

        Path file = Paths.get("ProductTestData.txt");
        BufferedWriter writer = Files.newBufferedWriter(file);

        for (String p : products)
        {
            writer.write(p);
            writer.newLine();
        }

        writer.close();
        System.out.println("ProductTestData.txt saved.");
    }
}

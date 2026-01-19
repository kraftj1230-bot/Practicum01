import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.Scanner;

public class PersonGenerator
{
    public static void main(String[] args) throws IOException
    {
        Scanner in = new Scanner(System.in);
        ArrayList<String> people = new ArrayList<>();
        boolean done = false;

        while (!done)
        {
            String id = SafeInput.getNonZeroLenString(in, "Enter ID");
            String first = SafeInput.getNonZeroLenString(in, "Enter First Name");
            String last = SafeInput.getNonZeroLenString(in, "Enter Last Name");
            String title = SafeInput.getNonZeroLenString(in, "Enter Title");
            int yob = SafeInput.getInt(in, "Enter Year of Birth");

            people.add(String.format("%s, %s, %s, %s, %d",
                    id, first, last, title, yob));

            done = !SafeInput.getYNConfirm(in, "Add another person?");
        }

        Path file = Paths.get("PersonTestData.txt");
        BufferedWriter writer = Files.newBufferedWriter(file);

        for (String p : people)
        {
            writer.write(p);
            writer.newLine();
        }

        writer.close();
        System.out.println("PersonTestData.txt saved.");
    }
}


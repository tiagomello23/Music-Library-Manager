import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.List;

public class FileManager
{
    List<String> fileContent = new ArrayList<>();
    
    @SuppressWarnings("UseSpecificCatch")
    public void ReadFile(String filePath)
    {
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line = reader.readLine();
            while(line != null)
            {
                fileContent.add(line);
                line = reader.readLine();
            }

            reader.close();
        } catch (Exception e) {
            System.out.println("Error reading the file.");
        }
    }

    @SuppressWarnings("UseSpecificCatch")
    public void WriteFile(String filePath)
    {

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            for(String line : fileContent)
            {
                writer.write(line);
                writer.newLine();
            }

            writer.close();
        } catch (Exception e) {
            System.out.println("Error writing in file.");
        }
    }

    @SuppressWarnings("UseSpecificCatch")
    public void WriteFile(String filePath, List<String> writeToFile)
    {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            for(String line : writeToFile)
            {
                writer.write(line);
                writer.newLine();
            }

            writer.close();
        } catch (Exception e) {
            System.out.println("Error writing in file.");
        }
    }

    @SuppressWarnings("UseSpecificCatch")
    public void WriteFile(String filePath, String stringToWrite)
    {

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath, true))) {
            writer.write(stringToWrite);
            writer.newLine();

            writer.close();
        } catch (Exception e) {
            System.out.println("Error writing in file.");
        }
    }
}

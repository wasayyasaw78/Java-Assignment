import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class FilterStudents {
    public static void main(String[] args) {
        String inputCsv = "students.csv";
        String outputCsv = "honor_students.csv";

        try (BufferedReader br = new BufferedReader(new FileReader(inputCsv));
             PrintWriter pw = new PrintWriter(new FileWriter(outputCsv))) {

            String line;
            boolean isHeader = true;

            while ((line = br.readLine()) != null) {
                if (isHeader) {
                    pw.println(line); // Write the header
                    isHeader = false;
                } else {
                    String[] data = line.split(",");
                    double gpa = Double.parseDouble(data[3]); // GPA is at index 3
                    
                    if (gpa >= 3.5) {
                        pw.println(line);
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

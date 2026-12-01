import java.io.*;

public class Search {
    public static void main(String[] args) throws IOException {
        if (args.length < 2) {
            System.out.println("Usage: search <pattern> <file>");
            return;
        }

        String pattern = args[0];
        BufferedReader reader = new BufferedReader(new FileReader(args[1]));

        String line;
        while ((line = reader.readLine()) != null) {
            if (line.contains(pattern)) {
                System.out.println(line);
            }
        }
        reader.close();
    }
}

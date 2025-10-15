import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class CricketRunsScored {
    private String batsmanName;
    private String stadiumName;
    private int runsScored;

    private static final String FILE_NAME = "cricket_data.txt";

    public CricketRunsScored(String batsmanName, String stadiumName, int runsScored) {
        this.batsmanName = batsmanName;
        this.stadiumName = stadiumName;
        this.runsScored = runsScored;
    }

    public String printReport() {
        return "🏏 Cricket Match Report 🏏\n" +
                "---------------------------------\n" +
                "Batsman: " + batsmanName + "\n" +
                "Stadium: " + stadiumName + "\n" +
                "Runs Scored: " + runsScored + "\n" +
                "---------------------------------\n" +
                "Status: " + getPerformanceStatus() + "\n";
    }

    private String getPerformanceStatus() {
        if (runsScored >= 100) return "🔥 Century! Outstanding performance!";
        else if (runsScored >= 50) return "💪 Half-century! Solid innings!";
        else if (runsScored > 0) return "⚡ Keep pushing, better luck next time!";
        else return "😬 Did not score.";
    }

    public void saveToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
            writer.write(batsmanName + "," + stadiumName + "," + runsScored);
            writer.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public String readFromFile() {
        StringBuilder data = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            data.append("📂 Saved Cricket Data:\n");
            data.append("---------------------------------\n");
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                data.append("Batsman: ").append(parts[0])
                        .append("\nStadium: ").append(parts[1])
                        .append("\nRuns: ").append(parts[2])
                        .append("\n---------------------------------\n");
            }
        } catch (IOException e) {
            data.append(" No data found or error reading file.");
        }
        return data.toString();
    }
}
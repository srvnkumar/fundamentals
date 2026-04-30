package org.example;

public class CsvDataProcessor extends DataProcessor {
    private String data;

    @Override
    protected void readData() {
        // Simulate reading CSV data
        data = "name,age\nAlice,30\nBob,25";
        audit("CSV data read successfully.");
    }

    @Override
    protected void processData() {
        // Simulate processing CSV data (e.g., parsing)
        String[] lines = data.split("\n");
        for (String line : lines) {
            System.out.println("Processing line: " + line);
        }
        audit("CSV data processed successfully.");
    }

    @Override
    protected void writeData() {
        // Simulate writing processed data to a new CSV file
        System.out.println("Writing processed data to output.csv");
        audit("CSV data written successfully.");
    }
}

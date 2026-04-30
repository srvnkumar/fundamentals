package org.example;

public class XmlDataProcessor extends DataProcessor {
    private String data;

    @Override
    protected void readData() {
        // Simulate reading XML data
        data = "<data><name>Alice</name><age>30</age></data>";
        audit("XML data read successfully.");
    }

    @Override
    protected void processData() {
        // Simulate processing XML data (e.g., parsing)
        System.out.println("Processing XML data: " + data);
        audit("XML data processed successfully.");
    }

    @Override
    protected void writeData() {
        // Simulate writing processed data to a new XML file
        System.out.println("Writing processed data to output.xml");
        audit("XML data written successfully.");
    }
}

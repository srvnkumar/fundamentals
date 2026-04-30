package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        DataProcessor csvProcessor = new CsvDataProcessor();
        csvProcessor.process();//same flow Different implementation

        System.out.println();

        DataProcessor xmlProcessor = new XmlDataProcessor();
        xmlProcessor.process();
    }
}
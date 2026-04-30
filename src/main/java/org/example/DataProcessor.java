package org.example;

/**
 * Abstract class defines the Template Method design pattern.
 * It contains a template method that defines the skeleton of an algorithm,
 */
public abstract class DataProcessor {
    // Template method
    public final void process() {
        readData();
        processData();
        writeData();
    }

    // Steps to be implemented by subclasses
    protected abstract void readData();
    protected abstract void processData();
    protected abstract void writeData();

    //Hook method (optional to override)
    protected void audit(String message) {
        System.out.println("Log: " + message);
    }
}

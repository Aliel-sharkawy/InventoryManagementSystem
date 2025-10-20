/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package inventory.management.system;

import java.io.File;
import java.io.PrintWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public abstract class Database {
    protected ArrayList<Record> records;
    protected String filename;

    public Database(String filename) {
        this.filename = filename;
        this.records = new ArrayList<>();
    }

   
    public abstract Record createRecordFrom(String line);

    // Read from file 
    public void readFromFile() {
        records.clear();
        try {
            File file = new File(filename);
            if (!file.exists()) {
                System.out.println("File not found: " + filename);
                return;
            }

            Scanner sc = new Scanner(file);

            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                Record record = createRecordFrom(line);
                if (record != null) {
                    records.add(record);
                }
            }

            sc.close();
            System.out.println(filename + " loaded successfully.");

        } catch (IOException e) {
            System.out.println("Error while reading file: " + e.getMessage());
        }
    }

    // Save to file
    public void saveToFile() { 
        try {
            PrintWriter writer = new PrintWriter(new FileWriter(filename));

            for (Record rec : records) {
                writer.println(rec.lineRepresentation());
            }

            writer.close();
            System.out.println(filename + " saved successfully.");

        } catch (IOException e) {
            System.out.println("Error while saving file: " + e.getMessage());
        }
    }

    // Return all records
    public ArrayList<Record> returnAllRecords() {
        return records;
    }

    // Check if a record exists by key
    public boolean contains(String key) {
    for (int i=0;i<records.size();i++) {
        Record rec=records.get(i);
        if (rec.getSearchKey().equals(key)) {
            return true;
        }
    }
    return false;
}

    // Get a record by key
   public Record getRecord(String key) {
    for (int i=0;i<records.size(); i++) {
        Record rec=records.get(i);
        if (rec.getSearchKey().equals(key)) {
            return rec;
        }
    }
    return null;
}

    // Add a record
    public void insertRecord(Record record){
        records.add(record);
        System.out.println("Record added successfully.");
    }

    // Delete a record by key
    public void deleteRecord(String key) {
        Record toRemove = null;
        for (int i = 0; i < records.size(); i++) {
           Record rec = records.get(i);
           if (rec.getSearchKey().equals(key)) {
               toRemove = rec;
               break;
        }
    }

        if (toRemove != null) {
            records.remove(toRemove);
            System.out.println("Record deleted successfully.");
        } else {
            System.out.println("Record not found.");
        }
    }
}

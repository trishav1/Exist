package com.activity2.utils;
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import org.apache.commons.io.FileUtils;

import com.activity2.services.RandomGenerator;

/**
 * Manages table data operations including file I/O, searching, editing, and sorting
 * Encapsulates table data and provides methods to manipulate it
 */
public class TableManager {
    private List<List<String[]>> table;
    private String fileName;
    private RandomGenerator randomGen;
    
    public TableManager() {
        this.table = new ArrayList<>();
        this.randomGen = new RandomGenerator();
    }
    
    public TableManager(String fileName) {
        this();
        this.fileName = fileName;
    }
    
    // Getter and Setter for fileName (Encapsulation)
    public String getFileName() {
        return fileName;
    }
    
    public void setFileName(String fileName) {
        this.fileName = fileName;
    }
    
    public int getRowCount() {
        return table.size();
    }
    
    public int getColumnCount(int row) {
        if (row >= 0 && row < table.size()) {
            return table.get(row).size();
        }
        return 0;
    }
    
    public boolean isEmpty() {
        return table.isEmpty();
    }
    
    /**
     * Reads file and parses data into table structure
     * Returns true if successful, false otherwise
     */
    public boolean loadFromFile() {
        try {
            File file = new File(fileName);
            if (!file.exists()) {
                System.out.println("File not found: " + fileName);
                return false;
            }
            
            table.clear();

            /* USING APACHE
             * gives all lines as a List<String> directly → no loop needed for reading.
             */
            List<String> lines = FileUtils.readLines(file, "UTF-8"); // Using Apache Commons IO
            // Parse each line and add to table
            for (String line : lines) {
                List<String[]> row = parseRowFromLine(line);
                table.add(row);
            }

            /* BEFORE APACHE - DELETE
            try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
                String line;
                
                while ((line = reader.readLine()) != null) {
                    List<String[]> row = parseRowFromLine(line);
                    table.add(row);
                }
            }*/
            
            return true;
            
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
            return false;
        } catch (Exception e) {
            System.out.println("Unexpected error reading file: " + e.getMessage());
            return false;
        }
    }
    
    /** Delete na
     * Helper method to parse a single line into row data
     */
    private List<String[]> parseRowFromLine(String line) {
        List<String[]> row = new ArrayList<>();
        String[] cells = line.split("\\),\\(");
        
        for (String cell : cells) {
            cell = cell.replace("(", "").replace(")", "");
            String[] keyValue = cell.split(",", 2);
            
            if (keyValue.length == 2) {
                row.add(new String[]{keyValue[0], keyValue[1]});
            } else {
                row.add(new String[]{cell, ""});
            }
        }
        
        return row;
    }

    private String rowToString(List<String[]> row) {
    return row.stream()
              .map(kv -> "(" + kv[0] + "," + kv[1] + ")")
              .collect(Collectors.joining(","));
    }
    
    /**
     * Saves current table data back to file
     */
    public boolean saveToFile() {
        /* Using Apache Commons IO 
         * 
         */ 
        try {
            File file = new File(fileName);
            List<String> lines = table.stream()
                                      .map(this::rowToString)
                                      .toList();
            FileUtils.writeLines(file, "UTF-8", lines, false);
            return true;

        /* BEFORE APACHE
        try (PrintWriter writer = new PrintWriter(new FileWriter(fileName))) {
            
            for (List<String[]> row : table) {
                writeRowToFile(writer, row);
            }
            
            return true;
        */ 

        } catch (IOException e) {
            System.out.println("Error saving file: " + e.getMessage());
            return false;
        } catch (Exception e) {
            System.out.println("Unexpected error saving file: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Helper method to write a single row to file
     */
    private void writeRowToFile(PrintWriter writer, List<String[]> row) {
        for (int j = 0; j < row.size(); j++) {
            String[] keyValue = row.get(j);
            writer.print("(" + keyValue[0] + "," + keyValue[1] + ")");
            if (j < row.size() - 1) {
                writer.print(",");
            }
        }
        writer.println();
    }
    
    /**
     * Searches for a term in the table and prints results
     */
    public void search(String searchTerm) {
        boolean found = false;
        
        for (int i = 0; i < table.size(); i++) {
            List<String[]> row = table.get(i);
            for (int j = 0; j < row.size(); j++) {
                String[] keyValue = row.get(j);
                
                int keyCount = countOccurrences(keyValue[0], searchTerm);
                int valueCount = countOccurrences(keyValue[1], searchTerm);
                
                if (keyCount > 0 || valueCount > 0) {
                    printSearchResult(searchTerm, i, j, keyCount, valueCount);
                    found = true;
                }
            }
        }
        
        if (!found) {
            System.out.println("Search term '" + searchTerm + "' not found in table");
        }
    }
    
    /**
     * Helper method to count occurrences of a substring
     */
    private int countOccurrences(String text, String searchTerm) {
        int count = 0;
        int index = 0;
        while ((index = text.indexOf(searchTerm, index)) != -1) {
            count++;
            index++;
        }
        return count;
    }
    
    /**
     * Helper method to print search results
     */
    private void printSearchResult(String searchTerm, int row, int col, int keyCount, int valueCount) {
        if (keyCount > 0 && valueCount > 0) {
            System.out.println(keyCount + " <" + searchTerm + "> at key and " + 
                             valueCount + "<" + searchTerm + "> at value of [" + row + "," + col + "]");
        } else if (keyCount > 0) {
            System.out.println(keyCount + " <" + searchTerm + "> at key of [" + row + "," + col + "]");
        } else if (valueCount > 0) {
            System.out.println(valueCount + " <" + searchTerm + "> at value of [" + row + "," + col + "]");
        }
    }
    
    /**
     * Edits a cell in the table
     */
    public boolean editCell(int row, int col, String editType, String newValue) {
        try {
            if (row < 0 || row >= table.size() || col < 0 || col >= table.get(row).size()) {
                System.out.println("Invalid cell coordinates");
                return false;
            }
            
            String[] keyValue = table.get(row).get(col);
            String oldKey = keyValue[0];
            String oldValue = keyValue[1];
            
            switch (editType) {
                case "key":
                    keyValue[0] = newValue;
                    System.out.println("Old key: " + oldKey + " -> New key: " + newValue);
                    break;
                case "value":
                    keyValue[1] = newValue;
                    System.out.println("Old value: " + oldValue + " -> New value: " + newValue);
                    break;
                case "both":
                    String[] parts = newValue.split(",", 2);
                    if (parts.length != 2) {
                        System.out.println("For both, use format: key,value");
                        return false;
                    }
                    keyValue[0] = parts[0];
                    keyValue[1] = parts[1];
                    System.out.println("Old: " + oldKey + "," + oldValue + 
                                     " -> New: " + parts[0] + "," + parts[1]);
                    break;
                default:
                    System.out.println("Invalid edit type");
                    return false;
            }
            
            return saveToFile();
            
        } catch (Exception e) {
            System.out.println("Error editing cell: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Adds a new row with specified number of cells containing random data
     */
    public boolean addRow(int numCells) {
        try {
            List<String[]> newRow = new ArrayList<>();
            
            for (int i = 0; i < numCells; i++) {
                String randomKey = randomGen.generateRandomASCII();
                String randomValue = randomGen.generateRandomASCII();
                newRow.add(new String[]{randomKey, randomValue});
            }
            
            table.add(newRow);
            return saveToFile();
            
        } catch (Exception e) {
            System.out.println("Error adding row: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Sorts a specific row by key values
     */
    public boolean sortRow(int rowIndex, String order) {
        try {
            if (rowIndex < 0 || rowIndex >= table.size()) {
                System.out.println("Invalid row index");
                return false;
            }
            
            List<String[]> row = table.get(rowIndex);
            
            if (row.isEmpty()) {
                System.out.println("Row is empty! Cannot sort");
                return false;
            }
            
            if (order.equals("desc")) {
                Collections.sort(row, (a, b) -> b[0].compareTo(a[0]));
            } else {
                Collections.sort(row, (a, b) -> a[0].compareTo(b[0]));
            }
            
            return true;
            
        } catch (Exception e) {
            System.out.println("Error sorting: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Resets table with new dimensions and random data
     */
    public boolean resetTable(int rows, int cols) {
        try {
            table.clear();
            
            for (int i = 0; i < rows; i++) {
                List<String[]> row = new ArrayList<>();
                for (int j = 0; j < cols; j++) {
                    String randomKey = randomGen.generateRandomASCII();
                    String randomValue = randomGen.generateRandomASCII();
                    row.add(new String[]{randomKey, randomValue});
                }
                table.add(row);
            }
            
            return saveToFile();
            
        } catch (Exception e) {
            System.out.println("Error resetting table: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Prints the entire table in formatted output
     */
    public void printTable() {
        if (table.isEmpty()) {
            System.out.println("Table is empty");
            return;
        }
        
        for (int i = 0; i < table.size(); i++) {
            List<String[]> row = table.get(i);
            for (int j = 0; j < row.size(); j++) {
                String[] keyValue = row.get(j);
                System.out.print(keyValue[0] + "," + keyValue[1]);
                if (j < row.size() - 1) {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}
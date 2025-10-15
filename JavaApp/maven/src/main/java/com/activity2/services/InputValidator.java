package com.activity2.services;
import java.util.Scanner;

/**
 * Handles all input validation and user input operations
 * Follows Single Responsibility Principle - only handles input validation
 */
public class InputValidator {
    private Scanner scanner;
    
    public InputValidator() {
        this.scanner = new Scanner(System.in);
    }
    
    /**
     * Validates and gets a valid file name from user
     */
    public String getValidFileName() {
        System.out.print("Input valid file name: ");
        return scanner.nextLine().trim();
    }
    
    /**
     * Validates row and column input in [row,col] format
     * Returns array with [row-1, col-1] (converted to 0-based indexing)
     */
    public int[] getValidRowCol(int maxRows, int maxCols) {
        while (true) {
            System.out.print("Edit cell [row,col]: ");
            String input = scanner.nextLine().trim();
            
            // Validate format
            if (!input.startsWith("[") || !input.endsWith("]") || !input.contains(",")) {
                System.out.println("Invalid format! Use [row,col] format");
                continue;
            }
            
            String[] parts = input.replace("[", "").replace("]", "").split(",");
            if (parts.length != 2) {
                System.out.println("Invalid format! Use [row,col] format");
                continue;
            }
            
            try {
                int row = Integer.parseInt(parts[0].trim()) - 1; // Convert to 0-based
                int col = Integer.parseInt(parts[1].trim()) - 1; // Convert to 0-based
                
                // Validate range
                if (row < 0 || row >= maxRows) {
                    System.out.println("Invalid row! Row must be between 1 and " + maxRows);
                    continue;
                }
                
                if (col < 0 || col >= maxCols) {
                    System.out.println("Invalid column! Column must be between 1 and " + maxCols);
                    continue;
                }
                
                return new int[]{row, col};
                
            } catch (NumberFormatException e) {
                System.out.println("Invalid numbers! Use numbers for row and col");
            }
        }
    }
    
    /**
     * Gets valid edit choice (key, value, or both)
     */
    public String getValidEditChoice() {
        while (true) {
            System.out.print("key, value or both? : ");
            String choice = scanner.nextLine().toLowerCase().trim();
            if (choice.equals("key") || choice.equals("value") || choice.equals("both")) {
                return choice;
            }
            System.out.println("Invalid choice! Use 'key', 'value', or 'both'");
        }
    }
    
    /**
     * Gets new value input for editing
     */
    public String getNewValue() {
        System.out.print("Input new value: ");
        return scanner.nextLine();
    }
    
    /**
     * Gets valid number of cells (1-20)
     */
    public int getValidCellCount() {
        while (true) {
            System.out.print("No. of Cells: ");
            String input = scanner.nextLine().trim();
            
            try {
                int numCells = Integer.parseInt(input);
                
                if (numCells <= 0) {
                    System.out.println("Number of cells must be greater than 0");
                    continue;
                }
                
                if (numCells > 20) {
                    System.out.println("Too many cells! Maximum is 20");
                    continue;
                }
                
                return numCells;
                
            } catch (NumberFormatException e) {
                System.out.println("Invalid number! Please enter a valid number");
            }
        }
    }
    
    /**
     * Gets valid row number for sorting
     */
    public int getValidSortRow(int maxRows) {
        while (true) {
            System.out.print("Row to sort: ");
            String input = scanner.nextLine().trim();
            
            try {
                int row = Integer.parseInt(input);
                
                if (row < 1 || row > maxRows) {
                    System.out.println("Invalid row! Row must be between 1 and " + maxRows);
                    continue;
                }
                
                return row - 1; // Convert to 0-based indexing
                
            } catch (NumberFormatException e) {
                System.out.println("Invalid number! Please enter a valid row number");
            }
        }
    }
    
    /**
     * Gets valid sort order (asc/desc)
     */
    public String getValidSortOrder() {
        while (true) {
            System.out.print("Order (asc/desc): ");
            String order = scanner.nextLine().toLowerCase().trim();
            
            if (order.equals("asc") || order.equals("desc")) {
                return order;
            }
            System.out.println("Invalid order! Use 'asc' or 'desc'");
        }
    }
    
    /**
     * Gets valid number of rows (1-50)
     */
    public int getValidRowCount() {
        while (true) {
            System.out.print("Number of rows: ");
            String input = scanner.nextLine().trim();
            
            try {
                int rows = Integer.parseInt(input);
                
                if (rows <= 0) {
                    System.out.println("Number of rows must be greater than 0");
                    continue;
                }
                
                if (rows > 50) {
                    System.out.println("Too many rows! Maximum is 50");
                    continue;
                }
                
                return rows;
                
            } catch (NumberFormatException e) {
                System.out.println("Invalid number! Please enter a valid number for rows");
            }
        }
    }
    
    /**
     * Gets valid number of columns (1-20)
     */
    public int getValidColumnCount() {
        while (true) {
            System.out.print("Number of columns: ");
            String input = scanner.nextLine().trim();
            
            try {
                int cols = Integer.parseInt(input);
                
                if (cols <= 0) {
                    System.out.println("Number of columns must be greater than 0");
                    continue;
                }
                
                if (cols > 20) {
                    System.out.println("Too many columns! Maximum is 20");
                    continue;
                }
                
                return cols;
                
            } catch (NumberFormatException e) {
                System.out.println("Invalid number! Please enter a valid number for columns");
            }
        }
    }
    
    /**
     * Gets search term input
     */
    public String getSearchTerm() {
        while (true) {
            System.out.print("Search term: ");
            String term = scanner.nextLine().trim();
            
            if (term.isEmpty()) {
                System.out.println("Search term cannot be empty!");
                continue;
            }
            
            return term;
        }
    }
    
    /**
     * Gets menu choice from user
     */
    public String getMenuChoice() {
        System.out.print("Choose option: ");
        return scanner.nextLine().toLowerCase().trim();
    }
    
    /**
     * Close scanner resource
     */
    public void close() {
        if (scanner != null) {
            scanner.close();
        }
    }
}
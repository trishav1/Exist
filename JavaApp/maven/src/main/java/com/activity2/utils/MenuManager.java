package com.activity2.utils;

import com.activity2.services.InputValidator;

/**
 * Manages the application menu and user interactions
 * Acts as a controller coordinating between different components
 */
public class MenuManager {
    private TableManager tableManager;
    private InputValidator inputValidator;
    
    public MenuManager(TableManager tableManager, InputValidator inputValidator) {
        this.tableManager = tableManager;
        this.inputValidator = inputValidator;
    }
    
    /**
     * Displays the main menu and handles user choices
     */
    public void showMainMenu() {
        while (true) {
            displayMenuOptions();
            String choice = inputValidator.getMenuChoice();
            
            if (!handleMenuChoice(choice)) {
                break; // Exit requested
            }
        }
    }
    
    /**
     * Displays menu options to user
     */
    private void displayMenuOptions() {
        System.out.println("\nMenu:");
        System.out.println("[ search ] - Search");
        System.out.println("[ edit ] - Edit");
        System.out.println("[ add_row ] - Add Row");
        System.out.println("[ print ] - Print");
        System.out.println("[ sort ] - Sort");
        System.out.println("[ reset ] - Reset");
        System.out.println("[ x ] - Exit");
    }
    
    /**
     * Handles user menu choice
     * @param choice user's menu selection
     * @return true to continue, false to exit
     */
    private boolean handleMenuChoice(String choice) {
        switch (choice) {
            case "search":
                handleSearch();
                break;
            case "edit":
                handleEdit();
                break;
            case "add_row":
                handleAddRow();
                break;
            case "print":
                tableManager.printTable();
                break;
            case "sort":
                handleSort();
                break;
            case "reset":
                handleReset();
                break;
            case "x":
                System.out.println("Goodbye!");
                return false;
            default:
                System.out.println("Invalid option!");
        }
        return true;
    }
    
    /**
     * Handles search functionality
     */
    private void handleSearch() {
        try {
            String searchTerm = inputValidator.getSearchTerm();
            tableManager.search(searchTerm);
        } catch (Exception e) {
            System.out.println("Error during search: " + e.getMessage());
        }
    }
    
    /**
     * Handles edit functionality
     */
    private void handleEdit() {
        try {
            if (tableManager.isEmpty()) {
                System.out.println("Table is empty! Cannot edit.");
                return;
            }
            
            // Get row and column to edit
            int[] coords = inputValidator.getValidRowCol(
                tableManager.getRowCount(), 
                tableManager.getColumnCount(0) // Assuming all rows have same column count
            );
            
            int row = coords[0];
            int col = coords[1];
            
            // Validate column count for specific row
            if (col >= tableManager.getColumnCount(row)) {
                System.out.println("Invalid column for this row!");
                return;
            }
            
            // Get edit choice
            String editChoice = inputValidator.getValidEditChoice();
            
            // Get new value with validation for 'both' option
            String newValue;
            if (editChoice.equals("both")) {
                do {
                    newValue = inputValidator.getNewValue();
                    if (newValue.split(",", 2).length == 2) {
                        break;
                    }
                    System.out.println("For both, use format: key,value");
                } while (true);
            } else {
                newValue = inputValidator.getNewValue();
            }
            
            // Perform edit
            if (tableManager.editCell(row, col, editChoice, newValue)) {
                tableManager.printTable();
            }
            
        } catch (Exception e) {
            System.out.println("Error during edit: " + e.getMessage());
        }
    }
    
    /**
     * Handles add row functionality
     */
    private void handleAddRow() {
        try {
            int numCells = inputValidator.getValidCellCount();
            
            if (tableManager.addRow(numCells)) {
                tableManager.printTable();
            }
            
        } catch (Exception e) {
            System.out.println("Error adding row: " + e.getMessage());
        }
    }
    
    /**
     * Handles sort functionality
     */
    private void handleSort() {
        try {
            if (tableManager.isEmpty()) {
                System.out.println("Table is empty! Cannot sort.");
                return;
            }
            
            int rowIndex = inputValidator.getValidSortRow(tableManager.getRowCount());
            String order = inputValidator.getValidSortOrder();
            
            if (tableManager.sortRow(rowIndex, order)) {
                tableManager.printTable();
            }
            
        } catch (Exception e) {
            System.out.println("Error during sort: " + e.getMessage());
        }
    }
    
    /**
     * Handles reset functionality
     */
    private void handleReset() {
        try {
            int rows = inputValidator.getValidRowCount();
            int cols = inputValidator.getValidColumnCount();
            
            if (tableManager.resetTable(rows, cols)) {
                tableManager.printTable();
            }
            
        } catch (Exception e) {
            System.out.println("Error during reset: " + e.getMessage());
        }
    }
}
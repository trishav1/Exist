package com.activity2.models;

import com.activity2.services.InputValidator;
import com.activity2.utils.MenuManager;
import com.activity2.utils.TableManager;

public class Main {
    public static void main(String[] args) {
        // Create core components
        InputValidator inputValidator = new InputValidator();
        TableManager tableManager = new TableManager();
        MenuManager menuManager = new MenuManager(tableManager, inputValidator);
        
        try {
            // Handle command line argument or get file name from user
            String fileName = getFileName(args, inputValidator);
            tableManager.setFileName(fileName);
            
            // Try to load the file
            if (loadTableData(tableManager, inputValidator)) {
                // Show table and start menu
                tableManager.printTable();
                menuManager.showMainMenu();
            }
            
        } finally {
            // Clean up resources
            inputValidator.close();
        }
    }
    
    /**
     * Gets file name from command line args or user input
     */
    private static String getFileName(String[] args, InputValidator inputValidator) {
        if (args.length > 0) {
            return args[0];
        }
        return inputValidator.getValidFileName();
    }
    
    /**
     * Attempts to load table data from file
     * Keeps asking for valid file until successful
     */
    private static boolean loadTableData(TableManager tableManager, InputValidator inputValidator) {
        // If command line argument was provided, try it first
        if (tableManager.getFileName() != null) {
            if (tableManager.loadFromFile()) {
                return true;
            }
        }
        
        // Keep asking for valid file name until successful
        while (true) {
            String fileName = inputValidator.getValidFileName();
            tableManager.setFileName(fileName);
            
            if (tableManager.loadFromFile()) {
                return true;
            }
        }
    }
} 

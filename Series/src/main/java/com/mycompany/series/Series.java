/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.series;

/**
 *
 * @author Manana
 */


  import java.util.ArrayList;
import java.util.Scanner;

public class Series {
    
    // Series model class to store TV series information
    public static class SeriesModel {
        public String SeriesId;
        public String SeriesName;
        public String SeriesAge;
        public String SeriesNumberOfEpisodes;
        
        // Constructor to initialize series data
        public SeriesModel(String id, String name, String age, String episodes) {
            this.SeriesId = id;
            this.SeriesName = name;
            this.SeriesAge = age;
            this.SeriesNumberOfEpisodes = episodes;
        }
    }
    
    // ArrayList to store all series data in memory
    private ArrayList<SeriesModel> seriesList;
    private Scanner scanner; // Scanner for user input
    
    // Constructor to initialize the application
    public Series() {
        seriesList = new ArrayList<>();
        scanner = new Scanner(System.in);
    }
    
    // Main method
    public static void main(String[] args) {
        Series seriesApp = new Series();
        seriesApp.startApplication();
    }
    
    // Method to start the application
    public void startApplication() {
        displayWelcomeScreen(); // Show welcome screen
        
        // Main application loop
        while (true) {
            displayMainMenu(); // Display the main menu
            String choice = scanner.nextLine(); // Get user choice
            
            // Process user choice
            switch (choice) {
                case "1":
                    CaptureSeries(); // Capture a new series
                    break;
                case "2":
                    SearchSeries(); // Search for a series
                    break;
                case "3":
                    UpdateSeries(); // Update series information
                    break;
                case "4":
                    DeleteSeries(); // Delete a series
                    break;
                case "5":
                    SeriesReport(); // Print series report
                    break;
                case "6":
                    ExitSeriesApplication(); // Exit the application
                    return; // Exit the loop and application
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }
    
    // Method to display the welcome screen
    private void displayWelcomeScreen() {
        System.out.println("LATEST SERIES - 2025");
        System.out.println("Enter (1) to launch menu or any other key to exit");
        String input = scanner.nextLine();
        
        // Exit if user doesn't press 1
        if (!input.equals("1")) {
            System.exit(0);
        }
    }
    
    // Method to display the main menu
    private void displayMainMenu() {
        System.out.println("\nPlease select one of the following menu items:");
        System.out.println("(1) Capture a new series");
        System.out.println("(2) Search for a series");
        System.out.println("(3) Update series age restriction");
        System.out.println("(4) Delete a series");
        System.out.println("(5) Print series report");
        System.out.println("(6) Exit Application");
        System.out.print("Enter your choice: ");
    }
    
    // Method to capture a new series
    public void CaptureSeries() {
        System.out.println("\nCAPTURE A NEW SERIES");
        System.out.println("2025");
        
        // Get series ID from user
        System.out.print("Enter the series id: ");
        String id = scanner.nextLine();
        
        // Get series name from user
        System.out.print("Enter the series name: ");
        String name = scanner.nextLine();
        
        String age = "";
        // Validate age restriction input
        while (true) {
            System.out.print("Enter the series age restriction: ");
            age = scanner.nextLine();
            
            // Check if input is numeric
            if (!isNumeric(age)) {
                System.out.println("You have entered an incorrect series age!!!");
                System.out.print("Please re-enter the series age >> ");
                continue;
            }
            
            // Check if age is within valid range (2-18)
            int ageValue = Integer.parseInt(age);
            if (ageValue < 2 || ageValue > 18) {
                System.out.println("You have entered an incorrect series age!!!");
                System.out.print("Please re-enter the series age >> ");
            } else {
                break; // Exit loop if input is valid
            }
        }
        
        // Get number of episodes from user
        System.out.print("Enter the number of episodes for " + name + ": ");
        String episodes = scanner.nextLine();
        
        // Create new series object and add to list
        SeriesModel newSeries = new SeriesModel(id, name, age, episodes);
        seriesList.add(newSeries);
        
        // Confirm successful processing
        System.out.println("Series processed successfully!!!");
        System.out.println("Enter (1) to launch menu or any other key to exit");
        String input = scanner.nextLine();
    }
    
    // Method to search for a series by ID
    public void SearchSeries() {
        System.out.print("\nEnter the series id to search: ");
        String searchId = scanner.nextLine();
        
        boolean found = false;
        // Iterate through series list to find matching ID
        for (SeriesModel series : seriesList) {
            if (series.SeriesId.equals(searchId)) {
                // Display series details if found
                System.out.println("\nSERIES ID: " + series.SeriesId);
                System.out.println("SERIES NAME: " + series.SeriesName);
                System.out.println("SERIES AGE RESTRICTION: " + series.SeriesAge);
                System.out.println("SERIES NUMBER OF EPISODES: " + series.SeriesNumberOfEpisodes);
                found = true;
                break;
            }
        }
        
        // Display error message if series not found
        if (!found) {
            System.out.println("Series with Series Id: " + searchId + " was not found!");
        }
        
        System.out.println("Enter (1) to launch menu or any other key to exit");
        String input = scanner.nextLine();
    }
    
    // Method to update series information
    public void UpdateSeries() {
        System.out.print("\nEnter the series id to update: ");
        String updateId = scanner.nextLine();
        
        SeriesModel foundSeries = null;
        // Find the series to update
        for (SeriesModel series : seriesList) {
            if (series.SeriesId.equals(updateId)) {
                foundSeries = series;
                break;
            }
        }
        
        // If series not found, display error and return
        if (foundSeries == null) {
            System.out.println("Series with Series Id: " + updateId + " was not found!");
            System.out.println("Enter (1) to launch menu or any other key to exit");
            String input = scanner.nextLine();
            return;
        }
        
        // Get updated series name
        System.out.print("Enter the series name: ");
        String newName = scanner.nextLine();
        
        String newAge = "";
        // Validate updated age restriction
        while (true) {
            System.out.print("Enter the age restriction: ");
            newAge = scanner.nextLine();
            
            // Check if input is numeric
            if (!isNumeric(newAge)) {
                System.out.println("You have entered an incorrect series age!!!");
                System.out.print("Please re-enter the series age >> ");
                continue;
            }
            
            // Check if age is within valid range
            int ageValue = Integer.parseInt(newAge);
            if (ageValue < 2 || ageValue > 18) {
                System.out.println("You have entered an incorrect series age!!!");
                System.out.print("Please re-enter the series age >> ");
            } else {
                break; // Exit loop if input is valid
            }
        }
        
        // Get updated number of episodes
        System.out.print("Enter the number of episodes: ");
        String newEpisodes = scanner.nextLine();
        
        // Update the series information
        foundSeries.SeriesName = newName;
        foundSeries.SeriesAge = newAge;
        foundSeries.SeriesNumberOfEpisodes = newEpisodes;
        
        // Confirm successful update
        System.out.println("Series updated successfully!");
        System.out.println("Enter (1) to launch menu or any other key to exit");
        String input = scanner.nextLine();
    }
    
    // Method to delete a series
    public void DeleteSeries() {
        System.out.print("\nEnter the series id to delete: ");
        String deleteId = scanner.nextLine();
        
        SeriesModel foundSeries = null;
        // Find the series to delete
        for (SeriesModel series : seriesList) {
            if (series.SeriesId.equals(deleteId)) {
                foundSeries = series;
                break;
            }
        }
        
        // If series not found, display error and return
        if (foundSeries == null) {
            System.out.println("Series with Series Id: " + deleteId + " was not found!");
            System.out.println("Enter (1) to launch menu or any other key to exit");
            String input = scanner.nextLine();
            return;
        }
        
        // Confirm deletion with user
        System.out.print("Are you sure you want to delete series " + deleteId + " from the system? Yes (y) to delete: ");
        String confirmation = scanner.nextLine();
        
        // Delete series if confirmed
        if (confirmation.equalsIgnoreCase("y")) {
            seriesList.remove(foundSeries);
            System.out.println("Series with Series Id: " + deleteId + " WAS deleted!");
        } else {
            System.out.println("Deletion cancelled.");
        }
        
        System.out.println("Enter (1) to launch menu or any other key to exit");
        String input = scanner.nextLine();
    }
    
    // Method to generate and display series report
    public void SeriesReport() {
        System.out.println("\nSERIES REPORT - 2025");
        
        // Check if there are any series to display
        if (seriesList.isEmpty()) {
            System.out.println("No series available in the system.");
        } else {
            // Display all series in the system
            for (int i = 0; i < seriesList.size(); i++) {
                SeriesModel series = seriesList.get(i);
                System.out.println("\nSeries " + (i + 1));
                System.out.println("SERIES ID: " + series.SeriesId);
                System.out.println("SERIES NAME: " + series.SeriesName);
                System.out.println("SERIES AGE RESTRICTION: " + series.SeriesAge);
                System.out.println("NUMBER OF EPISODES: " + series.SeriesNumberOfEpisodes);
            }
        }
        
        System.out.println("Enter (1) to launch menu or any other key to exit");
        String input = scanner.nextLine();
    }
    
    // Method to exit the application
    public void ExitSeriesApplication() {
        System.out.println("Thank you for using the Series Management Application. Goodbye!");
        scanner.close(); // Close scanner to prevent resource leak
    }
    
    // Helper method to check if a string is numeric
    private boolean isNumeric(String str) {
        try {
            Integer.parseInt(str); // Try to parse as integer
            return true; // Return true if successful
        } catch (NumberFormatException e) {
            return false; // Return false if parsing fails
        }
    }
}
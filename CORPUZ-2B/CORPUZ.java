/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package corpuz;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.Stack;

public class CORPUZ {

    public static void main(String[] args) {
        ArrayList<String> playlist = new ArrayList<>();
        Stack<ArrayList<String>> undoStack = new Stack<>();
        Stack<ArrayList<String>> redoStack = new Stack<>();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Spotify Playlist Simulator ---");
            System.out.println("1. Add song");
            System.out.println("2. Remove last song");
            System.out.println("3. Undo");
            System.out.println("4. Redo");
            System.out.println("5. View playlist");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");

            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number.");
                continue;
            }

            switch (choice) {
                case 1: // Add song
                    undoStack.push(new ArrayList<>(playlist));
                    redoStack.clear();
                    System.out.print("Enter song name: ");
                    String song = sc.nextLine();
                    playlist.add(song);
                    System.out.println("Song added!");
                    break;

                case 2: // Remove last song
                    if (playlist.isEmpty()) {
                        System.out.println("Playlist is empty! Nothing to remove.");
                    } else {
                        undoStack.push(new ArrayList<>(playlist));
                        redoStack.clear();
                        playlist.remove(playlist.size() - 1);
                        System.out.println("Last song removed!");
                    }
                    break;

                case 3: // Undo
                    if (undoStack.isEmpty()) {
                        System.out.println("Nothing to undo!");
                    } else {
                        redoStack.push(new ArrayList<>(playlist));
                        playlist = undoStack.pop();
                        System.out.println("Undo successful!");
                    }
                    break;

                case 4: // Redo
                    if (redoStack.isEmpty()) {
                        System.out.println("Nothing to redo!");
                    } else {
                        undoStack.push(new ArrayList<>(playlist));
                        playlist = redoStack.pop();
                        System.out.println("Redo successful!");
                    }
                    break;

                case 5: // View playlist
                    if (playlist.isEmpty()) {
                        System.out.println("Playlist is empty.");
                    } else {
                        System.out.println("Current Playlist:");
                        for (int i = 0; i < playlist.size(); i++) {
                            System.out.println((i + 1) + ". " + playlist.get(i));
                        }
                    }
                    break;

                case 6: // Exit
                    System.out.println("Exiting... Goodbye!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }
}
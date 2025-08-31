import java.util.Scanner;

public class SpotifyPlaylistSimulator {

    // playlist
    public String[] playlist = new String[100];
    public int pSize = 0;

    // undo stack (store snapshots)
    public String[][] undo = new String[100][100];
    public int undoTop = -1;

    // redo stack
    public String[][] redo = new String[100][100];
    public int redoTop = -1;

    // ----- helpers -----
    public void saveToUndo() {
        undoTop++;
        for (int i = 0; i < pSize; i++) {
            undo[undoTop][i] = playlist[i];
        }
        undo[undoTop][pSize] = null; // mark end
    }

    public void saveToRedo() {
        redoTop++;
        for (int i = 0; i < pSize; i++) {
            redo[redoTop][i] = playlist[i];
        }
        redo[redoTop][pSize] = null;
    }

    public void restoreFromUndo() {
        if (undoTop == -1) {
            System.out.println("Nothing to undo.");
            return;
        }
        saveToRedo(); // save current into redo
        loadSnapshot(undo[undoTop]);
        undoTop--;
        System.out.println("Undo done.");
    }

    public void restoreFromRedo() {
        if (redoTop == -1) {
            System.out.println("Nothing to redo.");
            return;
        }
        saveToUndo(); // save current into undo
        loadSnapshot(redo[redoTop]);
        redoTop--;
        System.out.println("Redo done.");
    }

    public void loadSnapshot(String[] snap) {
        pSize = 0;
        for (int i = 0; snap[i] != null; i++) {
            playlist[i] = snap[i];
            pSize++;
        }
    }

    // ----- playlist ops -----
    public void addSong(String song) {
        saveToUndo();
        redoTop = -1; // clear redo
        playlist[pSize] = song;
        pSize++;
        System.out.println("Added: " + song);
    }

    public void removeSong() {
        if (pSize == 0) {
            System.out.println("Playlist is empty, nothing to remove.");
            return;
        }
        saveToUndo();
        redoTop = -1; // clear redo
        String removed = playlist[pSize - 1];
        pSize--;
        System.out.println("Removed: " + removed);
    }

    public void viewPlaylist() {
        if (pSize == 0) {
            System.out.println("Playlist is empty.");
            return;
        }
        System.out.println("Current playlist:");
        for (int i = 0; i < pSize; i++) {
            System.out.println((i + 1) + ". " + playlist[i]);
        }
    }

    // ----- menu -----
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SpotifyPlaylistSimulator sim = new SpotifyPlaylistSimulator();

        while (true) {
            System.out.println("\nMenu:");
            System.out.println("1. Add song");
            System.out.println("2. Remove last song");
            System.out.println("3. Undo");
            System.out.println("4. Redo");
            System.out.println("5. View playlist");
            System.out.println("6. Exit");
            System.out.print("\nEnter choice: ");
           
            int ch = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (ch) {
                case 1:
                    System.out.print("Enter song name: ");
                    String song = sc.nextLine();
                    sim.addSong(song);
                    break;
                case 2:
                    sim.removeSong();
                    break;
                case 3:
                    sim.restoreFromUndo();
                    break;
                case 4:
                    sim.restoreFromRedo();
                    break;
                case 5:
                    sim.viewPlaylist();
                    break;
                case 6:
                    System.out.println("Goodbye!");
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
package lab4_singly_linked_list;
//was getting errors when using hyphens instead of underscores on the package name, so I changed it to underscores.

public class Playlist {
    private static class Node {
        Song song;
        Node next;

        // Node constructor...
        public Node(Song song) {
            this.song = song;
            this.next = null;
        }
    }

    private Node head;
    private Node tail;
    private Node currentNode;
    private int size;

    public Playlist() {
        this.head = null;
        this.tail = null;
        this.currentNode = null;
        this.size = 0;
    }

    public void addSong(Song song) {
        // Your implementation here...
        Node newSong = new Node(song);
        if (head == null) {
            // if this is the first song of the playlist
            head = newSong;
            tail = newSong;
        } else {
            tail.next = newSong;
            tail = newSong;
        }

    }

    public void removeSong(String title) {
        // Handle two cases: removing the head and removing from elsewhere.
        // Don't forget to update the tail if the last song is removed.

        // Case 1: Removing the head
        if (head != null && head.song.getTitle().equals(title)) {
            head = head.next;
            // Now empty list
            if (head == null) {
                tail = null;
            }
            return;
        }
        // Case 2: Removing from elsewhere
        Node current = head.next;
        Node prev = head;
        while (current != null) {
            if (current.song.getTitle().equals(title)) {
                prev.next = current.next; // skiping the current node
                if (current == tail) {
                    tail = prev;
                    current.next = null;
                }
                if (currentNode == current) {
                    currentNode = current.next; // move to the next song if the current song is removed
                }
                return;
            }
            // Move forward
            prev = current;
            current = current.next;
        }
        return; // if song is not found
    }

    public void playNext() {
        // If currentNode is null, start from the head.
        // Otherwise, advance to the next node.
        // If you reach the end, loop back to the head.
        if (currentNode == null) {
            currentNode = head; // start from the head
        }
        if (currentNode.next == null) {
            currentNode = head; // loop back
        } else {
            currentNode = currentNode.next; // move forward
        }
    }

    public void displayPlaylist() {
        // Traverse from the head and print each song.
        if (head == null) {
            System.out.println("No songs on the playlist.");
            return;
        }
        System.out.println("Playlist:");
        Node current = head;
        while (current != null) {
            System.out.println(current.song);
            current = current.next;
            current = current.next; // move forward
        }
    }

    // To be able to print next song too
    public Song getCurrentSong() {
        if (currentNode == null) {
            return null;
        }
        return currentNode.song;
    }
}

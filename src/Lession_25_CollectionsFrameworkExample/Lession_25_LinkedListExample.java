package Lession_25_CollectionsFrameworkExample;

import java.util.LinkedList;

public class Lession_25_LinkedListExample {
    public static void main(String[] args) {

        LinkedList<String> playlist = new LinkedList<>();

        //Add songs
        playlist.add("Madhuram");
        playlist.add("Koi Bole Ram Ram");
        playlist.add("Ik Omkar");
        playlist.add("Hare Rama Hare Krishna");

        System.out.println("Playlist: " + playlist);

        //Add a song at the beginning
        playlist.addFirst("Om Namah Sivay");

        //Add a song at the end
        playlist.addLast("Ganesh Arti");

        System.out.println("Playlist: " + playlist);

        //Access a song
        System.out.println("First song: " + playlist.getFirst());

        //Remove a song
        playlist.remove("Ganesh Arti");

        //Get a song of index 1
        System.out.println("Get a song of index-1: " + playlist.get(1));

        System.out.println("Playlist: " + playlist);

        //Total songs
        System.out.println("Total songs: " + playlist.size());
    }
}

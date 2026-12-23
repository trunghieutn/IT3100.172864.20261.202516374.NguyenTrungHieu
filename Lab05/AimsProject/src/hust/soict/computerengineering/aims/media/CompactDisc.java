package hust.soict.computerengineering.aims.media;

import java.util.ArrayList;
import hust.soict.computerengineering.aims.exception.PlayerException;
public class CompactDisc extends Disc implements Playable {
    private String artist;
    private ArrayList<Track> tracks = new ArrayList<Track>();

    public CompactDisc() {
        super();
    }

    public CompactDisc(int id, String title, String category, float cost,
                       int length, String director, String artist) {
        super(id, title, category, cost, length, director);
        this.artist = artist;
    }

    public String getArtist() {
        return artist;
    }

    public void addTrack(Track track) {
        if (!tracks.contains(track)) {
            tracks.add(track);
        }
    }

    public void removeTrack(Track track) {
        tracks.remove(track);
    }

    @Override
    public int getLength() {
        int totalLength = 0;

        for (Track track : tracks) {
            totalLength += track.getLength();
        }

        return totalLength;
    }
    
	
	@Override
	public void play() throws PlayerException {
	
	    if (tracks.isEmpty()) {
	        throw new PlayerException("ERROR: CD has no tracks!");
	    }
	
	    System.out.println("Playing CD: " + getTitle());
	    System.out.println("Artist: " + artist);
	
	    for (Track track : tracks) {
	        track.play();
	    }
	}

    @Override
    public String toString() {
        return "CD - " + getTitle()
                + " - " + getCategory()
                + " - " + artist
                + " - " + getDirector()
                + " - " + getLength()
                + " min - " + getCost() + " $";
    }
}
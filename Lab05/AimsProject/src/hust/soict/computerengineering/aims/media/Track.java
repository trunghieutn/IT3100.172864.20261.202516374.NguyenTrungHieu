
package hust.soict.computerengineering.aims.media;
import hust.soict.computerengineering.aims.exception.PlayerException;
import java.util.Objects;

public class Track implements Playable {
    private String title;
    private int length;

    public Track(String title, int length) {
        this.title = title;
        this.length = length;
    }

    public String getTitle() {
        return title;
    }

    public int getLength() {
        return length;
    }


	@Override
	public void play() throws PlayerException {
	
	    if (length <= 0) {
	        throw new PlayerException(
	                "ERROR: Track length must be greater than 0!"
	        );
	    }
	
	    System.out.println("Playing track: " + title);
	    System.out.println("Track length: " + length);
	}


    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Track)) return false;

        Track other = (Track) obj;
        return this.length == other.length
                && Objects.equals(this.title, other.title);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, length);
    }
}

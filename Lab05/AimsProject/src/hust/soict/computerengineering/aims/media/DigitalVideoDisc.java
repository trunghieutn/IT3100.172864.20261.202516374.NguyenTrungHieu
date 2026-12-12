package hust.soict.computerengineering.aims.media;

public class DigitalVideoDisc extends Disc implements Playable {
    private static int nbDigitalVideoDiscs = 0;

    private static int assignId() {
        nbDigitalVideoDiscs++;
        return nbDigitalVideoDiscs;
    }

    public DigitalVideoDisc(String title) {
        super(assignId(), title, null, 0, 0, null);
    }

    public DigitalVideoDisc(String category, String title, float cost) {
        super(assignId(), title, category, cost, 0, null);
    }

    public DigitalVideoDisc(String director, String category,
                            String title, float cost) {
        super(assignId(), title, category, cost, 0, director);
    }

    public DigitalVideoDisc(String title, String category,
                            String director, int length, float cost) {
        super(assignId(), title, category, cost, length, director);
    }
    @Override
    public void play() {
        if (getLength() > 0) {
            System.out.println("Playing DVD: " + getTitle());
            System.out.println("DVD length: " + getLength());
        } else {
            System.out.println("DVD length is invalid!");
        }
    }
    
    @Override
    public String toString() {
        return "DVD - " + getTitle()
                + " - " + getCategory()
                + " - " + getDirector()
                + " - " + getLength()
                + " min - " + getCost() + " $";
    }
}

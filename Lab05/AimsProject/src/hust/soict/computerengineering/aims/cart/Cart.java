
package hust.soict.computerengineering.aims.cart;

import java.util.ArrayList;
import java.util.Collections;

import hust.soict.computerengineering.aims.media.Media;
import hust.soict.computerengineering.aims.media.Playable;
import hust.soict.computerengineering.aims.media.DigitalVideoDisc;

public class Cart {
    private ArrayList<Media> itemsOrdered = new ArrayList<Media>();

    public Cart() {}

    public void addMedia(Media media) {
        if (!itemsOrdered.contains(media)) {
            itemsOrdered.add(media);
            System.out.println("The media has been added");
        } else {
            System.out.println("This media is already in the cart");
        }
    }

    public void removeMedia(Media media) {
        if (itemsOrdered.contains(media)) {
            itemsOrdered.remove(media);
            System.out.println("The media has been removed");
        } else {
            System.out.println("The media was not found");
        }
    }

    public float totalCost() {
        float total = 0;
        for (Media media : itemsOrdered) {
            total += media.getCost();
        }
        return total;
    }

    public void displayCart() {
        System.out.println("***********************CART***********************");
        System.out.println("Ordered Items:");

        if (itemsOrdered.isEmpty()) {
            System.out.println("The cart is empty.");
        }

        for (int i = 0; i < itemsOrdered.size(); i++) {
            System.out.println((i + 1) + ". " + itemsOrdered.get(i));
        }

        System.out.printf("Total cost: %.2f $\n", totalCost());
        System.out.println("**************************************************");
    }

    public void sortByTitleCost() {
        Collections.sort(itemsOrdered, Media.COMPARE_BY_TITLE_COST);
    }

    public void sortByCostTitle() {
        Collections.sort(itemsOrdered, Media.COMPARE_BY_COST_TITLE);
    }

    public Media searchById(int id) {
        for (Media media : itemsOrdered) {
            if (media.getId() == id) {
                return media;
            }
        }
        return null;
    }

    public ArrayList<Media> searchByTitle(String title) {
        ArrayList<Media> result = new ArrayList<Media>();

        for (Media media : itemsOrdered) {
            if (media.getTitle().toLowerCase().contains(title.toLowerCase())) {
                result.add(media);
            }
        }

        return result;
    }

    public Media searchByExactTitle(String title) {
        for (Media media : itemsOrdered) {
            if (media.getTitle().equalsIgnoreCase(title)) {
                return media;
            }
        }
        return null;
    }

    public void emptyCart() {
        itemsOrdered.clear();
    }

    public int getNumberOfDVDs() {
        int count = 0;

        for (Media media : itemsOrdered) {
            if (media instanceof DigitalVideoDisc) {
                count++;
            }
        }

        return count;
    }

    public ArrayList<Media> getItemsOrdered() {
        return itemsOrdered;
    }

	
	public void playMedia(Media media) {
	    if (media instanceof Playable) {
	        try {
	            ((Playable) media).play();
	        } catch (hust.soict.computerengineering.aims.exception.PlayerException e) {
	            System.out.println(e.getMessage());
	        }
	    } else {
	        System.out.println("This media cannot be played.");
	    }
	}

}

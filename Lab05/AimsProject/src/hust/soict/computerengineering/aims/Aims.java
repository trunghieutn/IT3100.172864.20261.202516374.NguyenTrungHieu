
package hust.soict.computerengineering.aims;

import java.util.ArrayList;
import java.util.Scanner;

import hust.soict.computerengineering.aims.cart.Cart;
import hust.soict.computerengineering.aims.store.Store;
import hust.soict.computerengineering.aims.media.Book;
import hust.soict.computerengineering.aims.media.CompactDisc;
import hust.soict.computerengineering.aims.media.DigitalVideoDisc;
import hust.soict.computerengineering.aims.media.Media;
import hust.soict.computerengineering.aims.media.Playable;
import hust.soict.computerengineering.aims.media.Track;
import hust.soict.computerengineering.aims.exception.PlayerException;
public class Aims {

    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        Store store = new Store();
        Cart cart = new Cart();

        // Initialize sample media
        DigitalVideoDisc dvd1 = new DigitalVideoDisc(
                "The Lion King", "Animation", "Roger Allers", 87, 19.95f);

        DigitalVideoDisc dvd2 = new DigitalVideoDisc(
                "Star Wars", "Science Fiction", "George Lucas", 124, 24.95f);

        DigitalVideoDisc dvd3 = new DigitalVideoDisc(
                "Aladin", "Animation", "Ron Clements", 90, 18.99f);

        Book book = new Book(101, "Java Programming", "Education", 50f);
        book.addAuthor("James Gosling");

        CompactDisc cd = new CompactDisc(
                102, "Greatest Hits", "Music", 80f,
                0, "Unknown", "Various Artists");

        cd.addTrack(new Track("Song One", 180));
        cd.addTrack(new Track("Song Two", 200));

        store.addMedia(dvd1);
        store.addMedia(dvd2);
        store.addMedia(dvd3);
        store.addMedia(book);
        store.addMedia(cd);

        int choice;

        do {
            showMenu();
            choice = readInt();

            switch (choice) {
                case 1:
                    storeMenu(store, cart);
                    break;

                case 2:
                    updateStoreMenu(store);
                    break;

                case 3:
                    cartMenu(cart);
                    break;

                case 0:
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 0);
    }

    // ================= MAIN MENU =================

    public static void showMenu() {
        System.out.println("\nAIMS:");
        System.out.println("--------------------------------");
        System.out.println("1. View store");
        System.out.println("2. Update store");
        System.out.println("3. See current cart");
        System.out.println("0. Exit");
        System.out.println("--------------------------------");
        System.out.print("Please choose a number: ");
    }

    // ================= STORE MENU =================

    public static void storeMenu(Store store, Cart cart) {

        int choice;

        do {
            store.displayStore();

            System.out.println("Options:");
            System.out.println("--------------------------------");
            System.out.println("1. See a media's details");
            System.out.println("2. Add a media to cart");
            System.out.println("3. Play a media");
            System.out.println("4. See current cart");
            System.out.println("0. Back");
            System.out.println("--------------------------------");
            System.out.print("Please choose a number: ");

            choice = readInt();

            switch (choice) {
                case 1:
                    showMediaDetails(store, cart);
                    break;

                case 2:
                    addMediaToCart(store, cart);
                    break;

                case 3:
                    playMediaInStore(store);
                    break;

                case 4:
                    cartMenu(cart);
                    break;

                case 0:
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 0);
    }

    // ================= MEDIA DETAILS =================

    public static void showMediaDetails(Store store, Cart cart) {

        System.out.print("Enter media title: ");
        String title = scanner.nextLine();

        Media media = store.searchByTitle(title);

        if (media == null) {
            System.out.println("Media not found.");
            return;
        }

        System.out.println("\nMedia information:");
        System.out.println(media);

        int choice;

        do {
            mediaDetailsMenu();
            choice = readInt();

            switch (choice) {
                case 1:
                    cart.addMedia(media);
                    if (media instanceof DigitalVideoDisc) {
                        System.out.println("Number of DVDs in cart: "
                                + cart.getNumberOfDVDs());
                    }
                    break;

                case 2:
                    playMedia(media);
                    break;

                case 0:
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 0);
    }

    public static void mediaDetailsMenu() {
        System.out.println("\nOptions:");
        System.out.println("--------------------------------");
        System.out.println("1. Add to cart");
        System.out.println("2. Play");
        System.out.println("0. Back");
        System.out.println("--------------------------------");
        System.out.print("Please choose a number: ");
    }

    // ================= ADD MEDIA TO CART =================

    public static void addMediaToCart(Store store, Cart cart) {

        System.out.print("Enter media title: ");
        String title = scanner.nextLine();

        Media media = store.searchByTitle(title);

        if (media == null) {
            System.out.println("Media not found.");
            return;
        }

        cart.addMedia(media);

        if (media instanceof DigitalVideoDisc) {
            System.out.println("Number of DVDs in cart: "
                    + cart.getNumberOfDVDs());
        }
    }

    // ================= PLAY MEDIA =================

    public static void playMediaInStore(Store store) {

        System.out.print("Enter media title: ");
        String title = scanner.nextLine();

        Media media = store.searchByTitle(title);

        if (media == null) {
            System.out.println("Media not found.");
            return;
        }

        playMedia(media);
    }


	public static void playMedia(Media media) {
	
	    if (media instanceof Playable) {
	        try {
	            ((Playable) media).play();
	        } catch (PlayerException e) {
	            System.out.println(e.getMessage());
	        }
	    } else {
	        System.out.println("This media cannot be played.");
	    }
	}


    // ================= UPDATE STORE =================

    public static void updateStoreMenu(Store store) {

        int choice;

        do {
            System.out.println("\nUPDATE STORE:");
            System.out.println("--------------------------------");
            System.out.println("1. Add media");
            System.out.println("2. Remove media");
            System.out.println("3. View store");
            System.out.println("0. Back");
            System.out.println("--------------------------------");
            System.out.print("Please choose a number: ");

            choice = readInt();

            switch (choice) {
                case 1:
                    addMediaToStore(store);
                    break;

                case 2:
                    removeMediaFromStore(store);
                    break;

                case 3:
                    store.displayStore();
                    break;

                case 0:
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 0);
    }

    public static void addMediaToStore(Store store) {

        System.out.println("\nChoose media type:");
        System.out.println("1. DVD");
        System.out.println("2. Book");
        System.out.println("3. CD");
        System.out.print("Your choice: ");

        int type = readInt();

        System.out.print("Enter title: ");
        String title = scanner.nextLine();

        System.out.print("Enter category: ");
        String category = scanner.nextLine();

        System.out.print("Enter cost: ");
        float cost = readFloat();

        Media media;

        switch (type) {

            case 1:
                System.out.print("Enter director: ");
                String director = scanner.nextLine();

                System.out.print("Enter length: ");
                int dvdLength = readInt();

                media = new DigitalVideoDisc(
                        title, category, director, dvdLength, cost);
                break;

            case 2:
                Book book = new Book(
                        200 + store.getItemsInStore().size(),
                        title, category, cost);

                System.out.print("Enter author (or leave blank): ");
                String author = scanner.nextLine();

                if (!author.isEmpty()) {
                    book.addAuthor(author);
                }

                media = book;
                break;

            case 3:
                System.out.print("Enter artist: ");
                String artist = scanner.nextLine();

                CompactDisc cd = new CompactDisc(
                        300 + store.getItemsInStore().size(),
                        title, category, cost, 0, "Unknown", artist);

                System.out.print("Enter number of tracks: ");
                int numberOfTracks = readInt();

                for (int i = 0; i < numberOfTracks; i++) {
                    System.out.print("Track " + (i + 1) + " title: ");
                    String trackTitle = scanner.nextLine();

                    System.out.print("Track " + (i + 1) + " length: ");
                    int trackLength = readInt();

                    cd.addTrack(new Track(trackTitle, trackLength));
                }

                media = cd;
                break;

            default:
                System.out.println("Invalid media type.");
                return;
        }

        store.addMedia(media);
    }

    public static void removeMediaFromStore(Store store) {

        System.out.print("Enter media title to remove: ");
        String title = scanner.nextLine();

        Media media = store.searchByTitle(title);

        if (media == null) {
            System.out.println("Media not found.");
        } else {
            store.removeMedia(media);
        }
    }

    // ================= CART MENU =================

    public static void cartMenu(Cart cart) {

        int choice;

        do {
            cart.displayCart();

            System.out.println("\nOptions:");
            System.out.println("--------------------------------");
            System.out.println("1. Filter media in cart");
            System.out.println("2. Sort media in cart");
            System.out.println("3. Remove media from cart");
            System.out.println("4. Play a media");
            System.out.println("5. Place order");
            System.out.println("0. Back");
            System.out.println("--------------------------------");
            System.out.print("Please choose a number: ");

            choice = readInt();

            switch (choice) {
                case 1:
                    filterCart(cart);
                    break;

                case 2:
                    sortCart(cart);
                    break;

                case 3:
                    removeMediaFromCart(cart);
                    break;

                case 4:
                    playMediaInCart(cart);
                    break;

                case 5:
                    placeOrder(cart);
                    break;

                case 0:
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 0);
    }

    // ================= FILTER CART =================

    public static void filterCart(Cart cart) {

        System.out.println("\nFilter by:");
        System.out.println("1. ID");
        System.out.println("2. Title");
        System.out.print("Your choice: ");

        int choice = readInt();

        if (choice == 1) {

            System.out.print("Enter media ID: ");
            int id = readInt();

            Media media = cart.searchById(id);

            if (media == null) {
                System.out.println("Media not found.");
            } else {
                System.out.println(media);
            }

        } else if (choice == 2) {

            System.out.print("Enter title keyword: ");
            String title = scanner.nextLine();

            ArrayList<Media> results = cart.searchByTitle(title);

            if (results.isEmpty()) {
                System.out.println("No matching media found.");
            } else {
                for (Media media : results) {
                    System.out.println(media);
                }
            }

        } else {
            System.out.println("Invalid choice.");
        }
    }

    // ================= SORT CART =================

    public static void sortCart(Cart cart) {

        System.out.println("\nSort by:");
        System.out.println("1. Title");
        System.out.println("2. Cost");
        System.out.print("Your choice: ");

        int choice = readInt();

        switch (choice) {
            case 1:
                cart.sortByTitleCost();
                System.out.println("Cart sorted by title.");
                cart.displayCart();
                break;

            case 2:
                cart.sortByCostTitle();
                System.out.println("Cart sorted by cost.");
                cart.displayCart();
                break;

            default:
                System.out.println("Invalid choice.");
        }
    }

    // ================= REMOVE FROM CART =================

    public static void removeMediaFromCart(Cart cart) {

        System.out.print("Enter media title to remove: ");
        String title = scanner.nextLine();

        Media media = cart.searchByExactTitle(title);

        if (media == null) {
            System.out.println("Media not found in cart.");
        } else {
            cart.removeMedia(media);
        }
    }

    // ================= PLAY FROM CART =================

    public static void playMediaInCart(Cart cart) {

        System.out.print("Enter media title: ");
        String title = scanner.nextLine();

        Media media = cart.searchByExactTitle(title);

        if (media == null) {
            System.out.println("Media not found in cart.");
        } else {
            playMedia(media);
        }
    }

    // ================= PLACE ORDER =================

    public static void placeOrder(Cart cart) {

        if (cart.getItemsOrdered().isEmpty()) {
            System.out.println("Your cart is empty. Cannot place order.");
            return;
        }

        System.out.println("An order has been created successfully!");
        System.out.printf("Total cost: %.2f $\n", cart.totalCost());

        cart.emptyCart();

        System.out.println("Your cart is now empty.");
    }

    // ================= INPUT HELPERS =================

    private static int readInt() {
        while (true) {
            try {
                int value = Integer.parseInt(scanner.nextLine().trim());
                return value;
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid integer: ");
            }
        }
    }

    private static float readFloat() {
        while (true) {
            try {
                float value = Float.parseFloat(scanner.nextLine().trim());
                return value;
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid number: ");
            }
        }
    }
}

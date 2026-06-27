package interfaces;

import exceptions.BookNotAvailableException;

/**
 * Contract for any item in the system that can be borrowed and returned.
 * Book implements this. Keeping it as an interface (not baked directly
 * into Book) means other item types (DVDs, equipment, etc.) could
 * implement it too without touching Book's code at all.
 */
public interface Borrowable {

    /**
     * Attempt to borrow this item.
     * @throws BookNotAvailableException if the item is already borrowed.
     */
    void borrow() throws BookNotAvailableException;

    /**
     * Return this item, making it available again.
     */
    void returnItem();

    /**
     * @return true if the item is currently available to borrow.
     */
    boolean isAvailable();
}

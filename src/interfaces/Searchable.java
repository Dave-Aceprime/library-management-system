package interfaces;

/**
 * Contract for anything that can be searched by a text query.
 * LibraryService implements this for searching books by title/author/ISBN.
 */
public interface Searchable<T> {

    /**
     * Search for items matching the given query.
     * @param query the search text (title, author name, ISBN, etc.)
     * @return a list of matching items (empty list if none found, never null)
     */
    java.util.List<T> search(String query);
}

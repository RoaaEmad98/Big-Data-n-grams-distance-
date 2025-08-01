import java.util.NoSuchElementException;

/** Implements the interface <code>FrequencyTable</code> using a
 *  binary search tree.
 *
 * @author Marcel Turcotte (turcott@eecs.uottawa.ca)
 */

public class TreeFrequencyTable implements FrequencyTable {

    // Stores the elements of this binary search tree (frequency
    // table)
    
    private static class Elem {
    
        private String key;
        private long count;
    
        private Elem left;
        private Elem right;
    
        private Elem(String key) {
            this.key = key;
            this.count = 0;
            left = null;
            right = null;
        }
    }

    private Elem root = null; // A reference to the root element
    private int size = 0; // The size of the tree

    /** The size of the frequency table.
     *
     * @return the size of the frequency table
     */
    
    public int size() {
        return size;
    }
  
    /** Creates an entry in the frequency table and initializes its
     *  count to zero.
     *
     * @param key key with which the specified value is to be associated
     */
  
    public void init(String key) {
        if ( key == null ) {
            throw new IllegalArgumentException( "null" );
        }
        
        if ( root == null ) root = new Elem ( key );
        else add( key, root );
    }
    
    private boolean add( String obj, Elem current ) {
        boolean result;
        int test = obj.compareTo( current.key );
        if ( test == 0 ) {
            result = false;
        } else if ( test < 0 ) {
            if ( current.left == null ) {
                current.left = new Elem( obj );
                result = true;
            } else {
                result = add( obj, current.left );
            }
        } else {
            if ( current.right == null ) {
                current.right = new Elem( obj );
                result = true;
            } else {
                result = add( obj, current.right );
            }
        }
        return result;
    }
  
    /** The method updates the frequency associed with the key by one.
     *
     * @param key key with which the specified value is to be associated
     */
  
    public void update(String key) {
        if ( key == null ) {
            throw new IllegalArgumentException( "null" );
        }

        (findElem ( key, root )).count++ ;
        
    }
    
    private Elem findElem ( String obj, Elem current ) {
        Elem result = current;
        if ( current != null ) {
            int test = obj.compareTo( current.key );
            if ( test == 0 ) {
                result = current;
            } else if ( test < 0 ) {
                result = findElem( obj, current.left );
            } else {
                result = findElem( obj, current.right );
            }
        }
        return result;
    }
  
    /**
     * Looks up for key in this TreeFrequencyTable, returns associated value.
     *
     * @param key value to look for
     * @return value the value associated with this key
     * @throws NoSuchElementException if the key is not found
     */
  
    public long get(String key) {
    
	if ( key == null ) {
            throw new IllegalArgumentException( "null" );
        }

        return (findElem ( key, root )).count;

    }
  
    /** Returns the list of keys in order, according to the method compareTo of the key
     *  objects.
     *
     *  @return the list of keys in order
     */

    public LinkedList<String> keys() {
        
        LinkedList<String> list = new LinkedList<String> ();
        addToList ( list, root );
        return list;

    }
    
    private void addToList ( LinkedList<String> list, Elem current ) {
        if ( current != null ) return;
        else {
            addToList ( list, current.left );
            list.addLast(current.key);
            addToList ( list, current.right );
            list.addLast(current.key);
        }
    }

    /** Returns the values in the order specified by the method compareTo of the key
     *  objects.
     *
     *  @return the values
     */

    public long[] values() {
        long [] v = new long [size()];
        addValues (v, -1, root);
        return v;
    }
    
    private void addValues (long [] v, int index, Elem current) {
        if ( current != null ) return;
        else {
            addValues ( v, index+1, current.left );
            v[index] = current.count;
            addValues ( v, index+1, current.right );
            v[index] = current.count;
        }
    }

    /** Returns a String representation of the tree.
     *
     * @return a String representation of the tree.
     */

    public String toString() {
        return toString( root );
    }

    // Helper method.
  
    private String toString(Elem current) {
    
        if (current == null) {
            return "{}";
        }
    
        return "{" + toString(current.left) + "[" + current.key + "," + current.count + "]" + toString(current.right) + "}";
    }
  
}

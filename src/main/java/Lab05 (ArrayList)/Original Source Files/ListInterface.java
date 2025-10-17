/**
 * This interface is for an array list class to be created
 * 
 * @author  unknown
 * @author  JavaScript7777
 * @version v1.00
 * @see     MyArrayList
 */
public interface ListInterface<E>
{

    /**
     * adds element x to the end of the list
     * 
     * @since v1.00
     */
    public boolean add(E x);
    
    /**
     * adds element x at a particular index in list
     * elements to the right of that index are moved over one space to the right
     * 
     * @since v1.00
     */
    public boolean add(int index, E x);

    /**
     * returns the number of elements in the list
     * 
     * @since v1.00
     */
    public int size();
    
    /**
     * changes the element at a specific index to x, returning the element that was originally there
     * 
     * @since v1.00
     */
    public E set(int index, E x);
    
    /**
     * returns the object at a specific index (first element is index 0)
     * 
     * @since v1.00
     */
    public E get(int index);
    
    /**
     * Removes element from position index, moving
     * elements at position index + 1 and higher to the
     * left (subtracts 1 from their indices) and adjusts
     * size; returns the element formerly at index
     * 
     * @since v1.00
     */
    public E remove(int index);

}
//create your own version of the ArrayList by completing this class definition
    //look in ListInterface to see what methods you need to create
public class MyArrayList<E> implements ListInterface<E>
{

    /**
     * stores the actual elements
     * 
     * @since v1.00
     */
    private E[] list;

    /**
     * used to keep track of the number of valid elements in the list
     * 
     * @since v1.00
     */
    private int numElements;

    /**
     * Sole constructor for my array list. Initializes
     * size to 0 and buffer size to 10
     * 
     * @since v1.00
     */
    public MyArrayList()
    {

            // initialize buffer size and size
        list = (E[])new Object[10];
        numElements = 0;

    }

    /**
     * make list twice as big, i.e. given [A, B, C, null], results
     * with [A, B, C, null, null, null, null, null]. To be used if
     * we add an element that would be over the capacity of list
     * 
     * @since v1.00
     */
    private void doubleCapacity() {

            // create new array with double the size
        E[] initial = list;
        list = (E[])new Object[initial.length*2];

            // copy the old elements over
        for (int i = 0; i < numElements; i++) {
            list[i] = initial[i];
        }

    }
    
    /**
     * make list half as big, i.e. given [A, B, C, null, null, null, null, null],
     * results with [A, B, C, null]. to be used if after removing an element, we
     * have less than 1/3 of the capacity of list being used
     * 
     * @since v1.00
     */
    private void cutCapacity() {

            // create new array with half the size
        E[] initial = list;
        list = (E[])new Object[initial.length/2];

            // copy the old elements over
        for (int i = 0; i < numElements; i++) {
            list[i] = initial[i];
        }

    }
    
    /**
     * Determines and returns the string representation of the object
     * 
     * @return the string representation of this arraylist
     */
    @Override
    public String toString()
    {

            // determines the string representation
        String ans = "[";
        int minusChars = 0;
        for (int i = 0; i < numElements; i++) {
            ans += list[i] + ", ";
            minusChars = 2;
        }
        ans = ans.substring(0, ans.length()-minusChars) + "]";

            // return the determined string
        return ans;

    }
    
    /**
     * Adds the given object to the array at the given index,
     * shifting the following elements in the array by 1.
     * returns true as required by list interface.
     * 
     * 
     * @param index the index at which to add the element
     * @param x     the element to add to the array
     * @return      true; as required by list interface
     * @since       v1.00
     */
    public boolean add(int index, E x) {

            // verify index is out of bounds
        if (index > numElements || index < 0) {

                // throw runtime exception if index is out of bounds
            throw new ArrayIndexOutOfBoundsException("Index: " + index + " out of bounds for array size: " + numElements);

        }

            // verify buffer size to fit the element
        if (++numElements == list.length) {

                // make room for new elements
            doubleCapacity();

        }
        
            // shift elements to make room at the index
        for (int i = numElements; i > index; i--) {
        
                // shift element
            list[i] = list[i-1];
        
        }

            // add the element
        list[index] = x;
        
            // return true
        return true;
        
    }

    /**
     * adds an element to the array at the very last index
     * 
     * @param x the object to add
     * @return  true; as required by list interface
     * @since   v1.00
     */
    public boolean add(E x) {

            // add the element to the end of the list; returning true
        return add(numElements, x);

    }

    /**
     * Removes the element at the given index, shifting the
     * elements that follow to the left, filling in the empty
     * space. The method returns the removed element.
     * 
     * @param index the index of the element to remove
     * @return      the element that was removed
     * @since       v1.00
     */
    public E remove(int index) {

            // verift index is in bounds
        if (index >= numElements || index < 0) {

                // throw runtime exception if index is out of bounds
            throw new ArrayIndexOutOfBoundsException("Index: " + index + " out of bounds for array size: " + numElements);

        }

            // remember old element
        E removed = list[index];

            // shift elements to fit the empty space
        for (int i = index; i < numElements-1; i++) {
            list[i] = list[i+1];
        }
        
            // save some amount of space
        list[numElements] = null;

            // check if buffer size can decrease
        if (--numElements <= list.length/3) {

                // halves the true size of the array
            cutCapacity();

        }

            // return the old element
        return removed;

    }

    /**
     * Returns the number of elements in the array.
     * 
     * @return the number of elements specified in the array
     */
    public int size() {

            // return the size of the array
        return numElements;

    }

    /**
     * Sets the array at the given index to the given element
     * 
     * @param index the index of the array to replace
     * @param x     the element to replace the array with
     * @return      the old, replaced element
     * @since       v1.00
     */
    public E set(int index, E x) {

            // verify index is in bounds
        if (index >= numElements || index < 0) {

                // throw runtime exception if index is out of bounds
            throw new ArrayIndexOutOfBoundsException("Index: " + index + " out of bounds for array size: " + numElements);

        }

            // replace and return the element at the index
        E replaced = list[index];
        list[index] = x;
        return x;

    }

    /**
     * Fetches an element at a given index.
     * 
     * @param index the index to fetch an element from
     * @return      the element that was fetched
     */
    public E get(int index) {

            // verify index is in bounds
        if (index >= numElements || index < 0) {

                // throw runtime exception if index is out of bounds
            throw new ArrayIndexOutOfBoundsException("Index: " + index + " out of bounds for array size: " + numElements);

        }

            // return the element at the index
        return list[index];

    }

}
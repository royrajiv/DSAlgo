package Array;

public class OrderedArray {
    private long[] a; // ref to array a
    private int nElems; // number of data items

    public OrderedArray(int maxSize) {
        this.nElems = 0;
        a = new long[maxSize];
    }

    public int size() {
        return nElems;
    }

    // sorted array -- NO duplicates
    public int find(long searchKey) {
        int lowerBound = 0;
        int upperBound = nElems - 1;
        int curIn;
        while (true) {
            curIn = (lowerBound + upperBound) / 2;
            if (a[curIn] == searchKey)
                return curIn; // found it
            else if (lowerBound > upperBound)
                return nElems; // can’t find it
            else // divide range
            {
                if (a[curIn] < searchKey)
                    lowerBound = curIn + 1; // it’s in upper half
                else
                    upperBound = curIn - 1; // it’s in lower half
            } // end else divide range
        }
    }

    // Sorted array -- NO duplicates
    public int find(long searchKey) {
        int left = 0;
        int right = nElems - 1;
        int middle;
    
        while (left <= right) {  // = needed since the last element needs to be matched too.
            middle = left + (right - left) / 2;  //prevents integer overflow
    
            if (a[middle] == searchKey) {
                return middle; // Found it
            }
    
            if (a[middle] < searchKey) {
                left = middle + 1; // Search upper half, since element present in upper half.
            } else {
                right = middle - 1; // Search lower half, since element present in lower half.
            }
        }
    
        return -1; // Not found
    }

    public void insert(long value) // put element into array
    {
        int j;
        for (j = 0; j < nElems; j++) // find where it goes
            if (a[j] > value) // (linear search)
                break;
        for (int k = nElems; k > j; k--) // move bigger ones up
            a[k] = a[k - 1];
        a[j] = value; // insert it
        nElems++; // increment size
    }

    public boolean delete(long value) {
        int j = find(value);
        if (j == nElems) // can’t find it
            return false;
        else // found it
        {
            for (int k = j; k < nElems; k++) // move bigger ones down
                a[k] = a[k + 1];
            nElems--; // decrement size
            return true;
        }
    }

    public void display() // displays array contents
    {
        for (int j = 0; j < nElems; j++) // for each element,
            System.out.print(a[j] + "  "); // display it
        System.out.println("  ");
    }
}


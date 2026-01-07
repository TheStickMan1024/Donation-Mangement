/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package adt;

/**
 *
 * @author User
 */
public class SortedArrayList<T extends Comparable<T>> implements ListInterface<T> {

    private T[] array;
    private int numberOfEntries;
    private static final int DEFAULT_CAPACITY = 25;

    public SortedArrayList() {
        this(DEFAULT_CAPACITY);
    }

    public SortedArrayList(int initialCapacity) {
        numberOfEntries = 0;
        array = (T[]) new Comparable[initialCapacity];
    }

    public boolean add(T newEntry) {
        if (isArrayFull()) {
            doubleArray();
        }

        int i = 0;
        while (i < numberOfEntries && newEntry.compareTo(array[i]) > 0) {
            i++;
        }
        makeRoom(i + 1);
        array[i] = newEntry;
        numberOfEntries++;
        sort();
        return true;
    }

    public boolean update(T anEntry, int givenPosition) {
        array[givenPosition - 1] = anEntry;
        return true;
    }

    public boolean remove(T anEntry) {
        if (numberOfEntries == 0) {
            return false;
        } else {
            int i = 0;
            while (i < numberOfEntries && array[i].compareTo(anEntry) < 0) {
                i++;
            }

            if (array[i].equals(anEntry)) {
                removeGap(i + 1);
                numberOfEntries--;
                sort();
                return true;
            }
        }
        return false;
    }

    @Override
    public T getEntry(int givenPosition) {
        T result = null;

        if ((givenPosition >= 1) && (givenPosition <= numberOfEntries)) {
            result = array[givenPosition - 1];
        }

        return result;
    }

    public void clear() {
        numberOfEntries = 0;
    }

    public int contains(T anEntry) {
        boolean found = false;
        for (int index = 0; !found && (index < numberOfEntries); index++) {
            if (array[index].equals(anEntry)) {
                found = true;
                return index;
            }
        }
        return -1;
    }

    public int getNumberOfEntries() {
        return numberOfEntries;
    }

    public boolean isEmpty() {
        return numberOfEntries == 0;
    }

    public String toString() {
        String outputStr = "";
        for (int index = 0; index < numberOfEntries; ++index) {
            outputStr += array[index] + "\n";
        }

        return outputStr;
    }

    private boolean isArrayFull() {
        return numberOfEntries == array.length;
    }

    private void doubleArray() {
        T[] oldList = array;
        int oldSize = oldList.length;

        array = (T[]) new Object[2 * oldSize];

        System.arraycopy(oldList, 0, array, 0, oldSize);
    }

    private void makeRoom(int newPosition) {
        int newIndex = newPosition - 1;
        int lastIndex = numberOfEntries - 1;

        for (int index = lastIndex; index >= newIndex; index--) {
            array[index + 1] = array[index];
        }
    }

    private void removeGap(int givenPosition) {
        int removedIndex = givenPosition - 1;
        int lastIndex = numberOfEntries - 1;

        for (int index = removedIndex; index < lastIndex; index++) {
            array[index] = array[index + 1];
        }
    }

    @Override
    public boolean isFull() {
        return false;
    }

    private void sort() {
        for (int i = 1; i < numberOfEntries; i++) {
            T key = array[i];
            int j = i - 1;

            while (j >= 0 && array[j].compareTo(key) > 0) {
                array[j + 1] = array[j];
                j = j - 1;
            }
            array[j + 1] = key;
        }
    }

    @Override
    public int binarySearch(T search) {
        int first = 0;
        int last = numberOfEntries - 1;
        while (first <= last) {
            int mid = (first + last) / 2;
            if (search.equals(array[mid])) {
                return mid;
            } else if (search.compareTo(array[mid]) < 0) {
                last = mid - 1;
            } else {
                first = mid + 1;
            }
        }
        return (last + 1);
    }

}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package adt;

/**
 *
 * @author User
 */
public interface ListInterface<T> {

    public boolean add(T newEntry);

    public boolean remove(T anEntry);
    
    public boolean update(T anEntry, int givenPosition);

    public int contains(T anEntry);

    public void clear();

    public int getNumberOfEntries();

    public boolean isEmpty();

    public boolean isFull();
    
    public int binarySearch(T search);
    
    public T getEntry(int givenPosition);
}

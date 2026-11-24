package repository;

import java.util.ArrayList;

public class Repository <T> {

    protected ArrayList<T> items = new ArrayList<>(); 

    // Add item
    public void addStudent(T newItem) {

        items.add(newItem);
    }

    // Display all items
    public synchronized ArrayList<T> getAll() {
        return new ArrayList<>(items);
    }

    // Count all items
    public int count() {
        return items.size();
    }
}

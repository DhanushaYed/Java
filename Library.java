import java.util.*;

class Library{

    Map<String, LibraryItem> m = new HashMap<>();

    public void addItem(String id,LibraryItem l){
        m.put(id, l);
    }

    public void findItem(String id){
        for(String s : m.keySet()){
            if(s.equals(id)){
                System.out.println("Found the item");
                LibraryItem l = m.get(id);
                l.displayInfo();
                return;
            }
        }
        System.out.println("The item with the given id is not found.");
    }

    public void displayItems(){
        for(String s : m.keySet()){
            LibraryItem l = m.get(s);
            l.displayInfo();
        }
    }
}
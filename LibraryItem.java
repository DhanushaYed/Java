abstract class LibraryItem{
    String id,title;
    boolean isAvailable =false;
    LibraryItem(String id, String title, boolean isAvailable){
        this.id=id;
        this.title=title;
        this.isAvailable=isAvailable;
    }
    public abstract void displayInfo();
}
class Book extends LibraryItem implements Borrowable {

    String author;

    public Book(String id, String title, boolean isAvailable, String author){
        super(id, title, isAvailable);
        this.author = author;
    }
    public void borrowItem(String userId) throws BookNotAvailableException{
        if(!isAvailable){
            throw new BookNotAvailableException("Exception, Book is not available.");
        }
        else{
            isAvailable = false;
            System.out.println("Book borrowed successfully.");
        }
    }

    public void returnItem(String userId) throws InvalidReturnException{
        if(!userId.equals(id)){
            throw new InvalidReturnException("Exception, User is not authorized to return the book.");
        }
        else{
            isAvailable = true;
            System.out.println("Book returned successfully.");
        }
    }

    public void displayInfo(){
        System.out.println("Id : "+id);
        System.out.println("Title : "+title);
        System.out.println("Author : "+author);
        if(isAvailable)
            System.out.println("Book is available.");
        else
            System.out.println("Book is not available.");
    }

}
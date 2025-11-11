class LibraryDemo{
    public static void main(String args[]){

        Book b1 = new Book("101","Maths",true,"A");
        Book b2 = new Book("102","Physics",true,"B");
        Book b3 = new Book("103","Chemistry",true,"C");

        Library l = new Library();
        l.addItem(b1.id,b1);
        l.addItem(b2.id,b2);
        l.addItem(b3.id,b3);

        l.displayItems();

        try {
            b1.borrowItem("101");
            b1.borrowItem("101");
        }
        catch(BookNotAvailableException e){
            System.out.println(e.getMessage());
        }

        l.displayItems();

        try {
            b1.returnItem("105");
        }
        catch(InvalidReturnException e){
            System.out.println(e.getMessage());
        }

        l.displayItems();

    }
}
class Book{
    private int id;
    private String title;
    private double price;

    public int getId(){return id;}
    public String getTitle(){return title;}
    public double getPrice(){return price;}

    public void setId(int id){this.id=id;}
    public void setTitle(String title){this.title=title;}
    public void setPrice(double price){this.price=price;}
}
public class S1Q21{
    public static void main(String args[]){
        Book b=new Book();
        b.setId(101);
        b.setTitle("Java basics");
        b.setPrice(550.6);
        System.out.println("ID: " +b.getId());
        System.out.println("ID: " +b.getTitle());
        System.out.println("ID: " +b.getPrice());

    }
}
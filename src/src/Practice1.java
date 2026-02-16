class Newspaper {
    void fetch(String title){
        System.out.println("Title: " + title);
    }

    void fetch(String title, String author){
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
    }

    void fetch(String title, String author, String content){
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Content: " + content);
    }
}

public class Practice1 {
    public static void main() {
        Newspaper n = new Newspaper();
        n.fetch("Dainik bhaskar");
        n.fetch("Dainik bhaskar", "Ravi");
        n.fetch("Dainik bhaskar", "Ravi",
                "This is 11th December Newspaper");
    }
}

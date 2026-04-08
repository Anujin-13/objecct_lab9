package Lab9;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        
        System.out.println("dasgal 1");
        Zoo<Animal> zoo = new Zoo<>();
        List<Lion> lions = Arrays.asList(new Lion("arslan"));
        List<Crane> cranes = Arrays.asList(new Crane("togoruu"));
        List<Animal> destination = new ArrayList<>();

        zoo.transferAnimals(lions, destination);
        zoo.transferAnimals(cranes, destination);

        for (Animal a : destination) {
            System.out.print(a.getName() + ", ");
        }
        System.out.println("\n");

        System.out.println("dasgal 2");
        Library lib = new Library();
        lib.addBook(new Book("svvn zam", 2020));
        lib.addBook(new Book("huuchin nom", 1990));
        
        Library.BookShelf shelf = lib.new BookShelf(2000);
        for (Book b : shelf) {
            System.out.println(b); 
        }
        System.out.println();

        System.out.println("dasgal 3");
        Stringprocessor processor = new Stringprocessor(); 
        List<String> words = Arrays.asList("java", "programming", "lab");
        
        processor.processStrings(words, 
            s -> s.length() > 5,                                  
            s -> new StringBuilder(s).reverse().toString(),       
            s -> System.out.println("garshil: " + s.toUpperCase()) 
        );
        System.out.println();

        System.out.println("dasgal 4");
        ProductAnalyzer analyzer = new ProductAnalyzer();
        List<Product> products = Arrays.asList(
            new Product("gutal", "huvtsas", 1500),
            new Product("tsamts", "huvtsas", 1200),
            new Product("talh", "hvns", 800)
        );

        Map<String, List<Product>> result = analyzer.analyze(products);
        System.out.println(result); 
    }
}
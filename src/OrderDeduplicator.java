import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

public class OrderDeduplicator{

    private static record Product (String sku, String name, double price){
    }

    public static List<Product> mergeAndSortCatalogs(List<List<Product>> catalogs){

        if (catalogs == null){
            return List.of();
        }

        return catalogs.stream()
                .filter(Objects::nonNull)   //фильтрует внешний список
                .flatMap(List::stream)
                .filter(Objects::nonNull)   //фильтрует внутренний список
                .distinct()
                .sorted(Comparator.comparingDouble(Product::price)
                        .thenComparing(Product::name))
                .toList();


    }

    public static void main(String[] args){

        List<List<Product>> catalogs = Arrays.asList(
                List.of(
                        new Product("SKU-1", "Клавиатура", 3500.0),
                        new Product("SKU-2", "Мышь", 1500.0)
                ),
                null,
                Arrays.asList(
                        new Product("SKU-2", "Мышь", 1500.0),       // Полный дубликат -> должен удалиться
                        null,                                       // Мусор -> должен отфильтроваться
                        new Product("SKU-3", "Коврик", 1500.0),     // Та же цена 1500.0 -> пойдёт раньше Мыши по алфавиту!
                        new Product("SKU-4", "Монитор", 25000.0)
                )
        );

        List<Product> result = mergeAndSortCatalogs(catalogs);
        result.forEach(System.out::println);

        System.out.println(mergeAndSortCatalogs(null));

    }

}

package org.csystem.app.streams.collectorsex;

import com.karandev.io.util.console.Console;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;
import lombok.extern.slf4j.Slf4j;
import org.csystem.util.datasource.factory.ProductFactory;
import org.csystem.util.datasource.product.ProductInfo;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.TreeMap;
import java.util.stream.Collectors;

import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;

@Slf4j
public class CollectorsMapEx {
    private static ProductInfo mergeFunctionCallback(ProductInfo currentProduct, ProductInfo newProduct)
    {
        currentProduct.setName("%s + %s".formatted(currentProduct.getName(), newProduct.getName()));
        currentProduct.setStock(currentProduct.getStock() + newProduct.getStock());
        currentProduct.setCost(currentProduct.getCost().add(newProduct.getCost()));
        currentProduct.setPrice(currentProduct.getPrice().compareTo(newProduct.getPrice()) > 0 ? currentProduct.getPrice() : newProduct.getPrice());
        return currentProduct;
    }

    private static void dataExistCallback(ProductFactory productFactory)
    {
        var map = productFactory.PRODUCTS.stream()
                .filter(p -> p.getId() > 0)
                .collect(Collectors.toMap(p -> p.getId(), p -> p, CollectorsMapEx::mergeFunctionCallback, TreeMap::new));
//                .collect(Collectors.toUnmodifiableMap(p -> p.getId(), p -> p, CollectorsMapEx::mergeFunctionCallback));
//                .collect(Collectors.toMap(p -> p.getId(), p -> p, CollectorsMapEx::mergeFunctionCallback));
//                .collect(Collectors.toUnmodifiableMap(p -> p.getId(), p -> p));
//                .collect(Collectors.toMap(p -> p.getId(), p -> p));

        map.keySet().forEach(k -> Console.writeLine("(%d -> %s)", k, map.get(k)));
    }

    public static void run(String[] args)
    {
        try {
            checkLengthEquals(args.length, 1, "Wrong number of arguments");
            ProductFactory.loadFromTextFile(args[0])
                    .ifPresentOrElse(CollectorsMapEx::dataExistCallback,
                            () -> Console.Error.writeLine("Data not exist!..."));
        }
        catch (IOException e) {
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());
        }
        catch (Exception e) {
            Console.Error.writeLine("Error occurred :%s", e.getMessage());
        }
    }
}

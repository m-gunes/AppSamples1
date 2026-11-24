package org.csystem.app.streams.collectorsex;

import com.karandev.io.util.console.Console;
import lombok.extern.slf4j.Slf4j;
import org.csystem.util.datasource.factory.ProductFactory;

import java.io.IOException;
import java.util.stream.Collectors;

import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;
import static java.util.stream.Collectors.toList;
import static java.util.stream.Collectors.toUnmodifiableList;

@Slf4j
public class CollectorsEx {
    private static void dataExistCallback(ProductFactory productFactory)
    {
        var products = productFactory.PRODUCTS.stream()
                .distinct()
                .sorted((p1, p2) -> p2.getStock() - p1.getStock())
                // .collect(toList()); // Collectors.toList
                // .collect(toUnmodifiableList()); // Collectors.toUnmodifiableList
                .toList();


        products.forEach(Console::writeLine);
    }

    public static void run(String[] args)
    {
        try {
            checkLengthEquals(args.length, 1, "Wrong number of arguments");
            ProductFactory.loadFromTextFile(args[0])
                    .ifPresentOrElse(CollectorsEx::dataExistCallback,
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

package org.csystem.app.streams.collectorsex;

import com.karandev.io.util.console.Console;
import org.csystem.util.datasource.factory.ProductFactory;

import java.io.IOException;
import java.util.stream.Collectors;

import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;

public class CollectorsSetEx {
    private static void dataExistCallback(ProductFactory productFactory)
    {
        var product = productFactory.PRODUCTS.stream()
                .filter(p -> p.getStock() > 0)
//                .collect(Collectors.toSet())
                .collect(Collectors.toUnmodifiableSet());

        product.forEach(Console::writeLine);
    }

    public static void run(String[] args)
    {
        try {
            checkLengthEquals(args.length, 1, "Wrong number of arguments");
            ProductFactory.loadFromTextFile(args[0])
                    .ifPresentOrElse(CollectorsSetEx::dataExistCallback,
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

package org.csystem.app.streams;

import com.karandev.io.util.console.Console;
import lombok.extern.slf4j.Slf4j;
import org.csystem.util.datasource.factory.ProductFactory;

import java.io.IOException;

import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;

@Slf4j
public class DistinctEx {
    private static void dataExistCallback(ProductFactory productFactory)
    {
        productFactory.PRODUCTS.stream()
                .distinct()
                .forEach(p-> log.info("{}", p));
    }

    public static void run(String[] args)
    {
        try {
            checkLengthEquals(args.length, 1, "Wrong number of arguments");
            ProductFactory.loadFromTextFile(args[0])
                    .ifPresentOrElse(DistinctEx::dataExistCallback,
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



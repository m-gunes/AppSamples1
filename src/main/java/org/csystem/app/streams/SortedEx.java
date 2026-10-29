package org.csystem.app.streams;

import com.karandev.io.util.console.Console;
import org.csystem.util.datasource.factory.ProductFactory;
import org.csystem.util.datasource.product.ProductInfo;

import java.io.IOException;
import java.util.*;
import java.util.stream.IntStream;

import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;

public class SortedEx {
    private static void dataExistCallbackAsc(ProductFactory productFactory)
    {
        productFactory.PRODUCTS.stream()
                .distinct()
                .sorted()
                .forEach(Console::writeLine);
    }

    private static void dataExistCallbackDesc(ProductFactory productFactory)
    {
        productFactory.PRODUCTS.stream()
                .distinct()
                //.sorted((p1, p2) -> p2.getPrice().compareTo(p1.getPrice())) // v1
                .sorted(Comparator.reverseOrder())
                .forEach(Console::writeLine);
    }

    private static void dateExistCallbackByProductStock(ProductFactory productFactory)
    {
        productFactory.PRODUCTS.stream()
                .distinct()
                // .sorted((p1, p2) -> p1.getStock() - p2.getStock())
                .sorted(Comparator.comparingInt(ProductInfo::getStock))
                .forEach(Console::writeLine);
    }

    private static void dateExistCallbackByProductStockDesc(ProductFactory productFactory)
    {
        productFactory.PRODUCTS.stream()
                .distinct()
                .sorted((p1, p2) -> p2.getStock() - p1.getStock())
                .forEach(Console::writeLine);
    }
    public static void productsAscOrder(String[] args)
    {
        try {
            checkLengthEquals(args.length, 1, "Wrong number of arguments");
            ProductFactory.loadFromTextFile(args[0])
                    .ifPresentOrElse(SortedEx::dataExistCallbackAsc,
                            () -> Console.Error.writeLine("Data not exist!..."));
        }
        catch (IOException e) {
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());
        }
        catch (Exception e) {
            Console.Error.writeLine("Error occurred :%s", e.getMessage());
        }
    }

    public static void productsDescOrder(String[] args)
    {
        try {
            checkLengthEquals(args.length, 1, "Wrong number of arguments");
            ProductFactory.loadFromTextFile(args[0])
                    .ifPresentOrElse(SortedEx::dataExistCallbackDesc,
                            () -> Console.Error.writeLine("Data not exist!..."));
        }
        catch (IOException e) {
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());
        }
        catch (Exception e) {
            Console.Error.writeLine("Error occurred :%s", e.getMessage());
        }
    }

    /*
     Aşağıdaki örnekte komut satırından alınan n değeri için n, a ve b değerleri için [a, b]aralığında rassal olarak n tane
     birbirinden farklı asal sayı artan sırada dizilmektedir.
     Şüphesiz n sayısı [a, b] aralığındaki birbirinden farklı asal sayıların sayısından büyükse sonsuz döngü oluşur
     */

    private static void generatePrimeNumbers(String[] args)
    {
        try {
            checkLengthEquals(args.length, 3, "Wrong number of arguments");
            var n = Integer.parseInt(args[0]);
            var a = Integer.parseInt(args[1]);
            var b = Integer.parseInt(args[2]);
            var random = new Random();

            //IntStream.generate(() -> random.nextInt(a, b + 1))
            random.ints(a, b + 1)
                    .filter(NumberUtil::isPrime)
                    .distinct()
                    .limit(n)
                    .sorted()
                    .forEach(Console::writeLine);

            Console.writeLine();
        }
        catch (NumberFormatException ignore) {
            Console.Error.writeLine("Invalid value(s)");
        }
        catch (Exception e) {
            Console.Error.writeLine("Error occurred :%s", e.getMessage());
        }
    }

    public static void run(String[] args)
    {
        generatePrimeNumbers(args);
    }
}

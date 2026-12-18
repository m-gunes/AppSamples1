package org.csystem.app.streams.collectorsex;

import com.karandev.io.util.console.Console;
import lombok.extern.slf4j.Slf4j;
import org.csystem.util.datasource.factory.EmployeeFactory;
import org.csystem.util.datasource.factory.ProductFactory;
import org.csystem.util.datasource.factory.TextFactory;
import org.csystem.util.datasource.product.ProductInfo;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.TreeMap;
import java.util.stream.Collectors;

import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;

@Slf4j
public class CollectorsFlatMapEx {

    private static void runTextFactory(String [] args)
    {
        try {
            checkLengthEquals(args.length, 2, "Wrong number of arguments");
            var count = Integer.parseInt(args[1]);

            if (count < 1)
                throw new NumberFormatException();

            var textFactory = TextFactory.loadFromTextFile(Path.of(args[0]));
            var opt = textFactory.LINES.stream()
                    .limit(count)
                    .flatMap(s -> Arrays.stream(s.split("[ ,.]")))
                    .reduce("%s-%s"::formatted);

            opt.ifPresentOrElse(Console::writeLine, () -> Console.writeLine("No any text!!"));

        }
        catch (NumberFormatException ignore) {
            Console.Error.writeLine("Invalid count value!...");
        }
        catch (IOException e) {
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());
        }
        catch (Exception e) {
            Console.Error.writeLine("Error occurred :%s", e.getMessage());
        }
    }


    private static void runEmployeeFactory(String [] args)
    {
        try {
            checkLengthEquals(args.length, 2, "Wrong number of arguments");
            var count = Integer.parseInt(args[1]);

            if (count < 1)
                throw new NumberFormatException();

            var textFactory = EmployeeFactory.loadFromTextFile(Path.of(args[0]));
            var opt = textFactory.EMPLOYEES.stream()
                    .limit(count)
                    .flatMap(s -> s.getEmails().stream())
                    .reduce("%s-%s"::formatted);

            opt.ifPresentOrElse(Console::writeLine, () -> Console.writeLine("No any text!!"));

        }
        catch (NumberFormatException ignore) {
            Console.Error.writeLine("Invalid count value!...");
        }
        catch (UncheckedIOException e) {
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());
        }
        catch (Exception e) {
            Console.Error.writeLine("Error occurred :%s", e.getMessage());
        }
    }

    public static void run(String[] args)
    {
        runEmployeeFactory(args);
    }
}

package org.csystem.app.streams.collectorsex;

import com.karandev.io.util.console.Console;
import org.csystem.util.datasource.factory.EmployeeFactory;

import java.io.UncheckedIOException;
import java.util.HashSet;
import java.util.stream.Collectors;

import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;

public class ToCollectionEx {
    public static void run(String[] args)
    {
        try {
            checkLengthEquals(args.length, 1, "Wrong number of arguments");

            var factory = EmployeeFactory.loadFromTextFile(args[0]);

            var emails = factory.EMPLOYEES
                    .stream()
                    .flatMap(e -> e.getEmails().stream())
//                    .collect(Collectors.toCollection(ArrayList::new));
//                    .collect(Collectors.toCollection(LinkedList::new));
                    .collect(Collectors.toCollection(HashSet::new));

            emails.forEach(Console::writeLine);
        }
        catch (UncheckedIOException e) {
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());
        }
        catch (Exception e) {
            Console.Error.writeLine("Error occurred :%s", e.getMessage());
        }
    }
}
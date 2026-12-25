package org.csystem.app.streams;

import com.karandev.io.util.console.Console;
import org.csystem.util.datasource.employee.Employee;
import org.csystem.util.datasource.factory.EmployeeFactory;

import java.io.UncheckedIOException;
import java.util.stream.IntStream;

import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;

public class SummaryStatistics {
    private static void statisticEx()
    {
        var statistics = IntStream.generate(() -> Console.readInt("Input a number:"))
                .takeWhile(v -> v != 0)
                .summaryStatistics();

        Console.writeLine("Minimum:%d%nMaximum:%d%nAverage:%f%nCount:%d", statistics.getMin(), statistics.getMax(), statistics.getAverage(), statistics.getCount());
    }
    private static void employeeStatisticsEx(String [] args)
    {
        try {
            checkLengthEquals(args.length, 1, "Wrong number of arguments");

            var factory = EmployeeFactory.loadFromTextFile(args[0]);

            var statistics = factory.EMPLOYEES
                    .stream()
                    .mapToDouble(Employee::getAge)
                    .summaryStatistics();

            Console.writeLine("Minimum:%f%nMaximum:%f%nAverage:%f%nCount:%d", statistics.getMin(), statistics.getMax(), statistics.getAverage(), statistics.getCount());
        }
        catch (UncheckedIOException e) {
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());
        }
        catch (Exception e) {
            Console.Error.writeLine("Error occurred :%s", e.getMessage());
        }
    }


    public static void run(String [] args)
    {
        employeeStatisticsEx(args);
    }
}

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
public class CollectorsMap2Ex {

    public static void run(String[] args)
    {
            var e1 = new Employee("Ali");
            e1.getEmail().add("ali@gmail.com");
            e1.getEmail().add("ali@yahoo.com");
            e1.getEmail().add("ali@mns.com");

            var e2 = new Employee("Veli");
            e2.getEmail().add("veli@gmail.com");
            e2.getEmail().add("veli@yahoo.com");
            e2.getEmail().add("veli@mns.com");
            e2.getEmail().add("veli@yandex.com");

            var employees = List.of(e1, e2);
            var list = employees.stream()
//                    .map(e -> e.getEmail()) // result -> [ [...], [...] ]
                    .flatMap(e -> e.getEmail().stream()) // [...]
                    .toList();

            Console.writeLine(list);

            var emails = employees.stream()
                    .flatMap(e -> e.getEmail().stream())
                    .filter(e -> e.startsWith("v"))
                    .reduce("%s;%s"::formatted);

            Console.writeLine(emails);
    }
}

@Accessors(prefix = "m_")
@Getter
@Setter
class Employee {
    private String m_name;
    private final List<String> m_email = new ArrayList<>();

    public Employee(String name)
    {
        m_name = name;
    }
}

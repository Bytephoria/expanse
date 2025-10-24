package team.bytephoria.expanse.example.context;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public final class ExampleGlobal {

    public String getDate() {
        return LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
    }

    public String getBrand() {
        return "Bytephoria";
    }
}
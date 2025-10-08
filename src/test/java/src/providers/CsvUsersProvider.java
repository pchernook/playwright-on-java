package src.providers;

import org.testng.annotations.DataProvider;
import com.univocity.parsers.csv.*;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class CsvUsersProvider {
    @DataProvider(name = "userCreds")
    public static Iterator<Object[]> userCreds(){
        List<Object[]> rows = new ArrayList<>();
        try (InputStream in = CsvUsersProvider.class.getClassLoader().getResourceAsStream("data/users.csv")) {
            if (in == null) throw new IllegalStateException("CSV 'data/users.csv' not found on classpath");
            CsvParserSettings settings = new CsvParserSettings();
            settings.setHeaderExtractionEnabled(true);
            CsvParser parser = new CsvParser(settings);
            List<com.univocity.parsers.common.record.Record> all = parser.parseAllRecords(in);
            for (var r : all){
                rows.add(new Object[]{ r.getString("username"), r.getString("password") });
            }
        } catch (Exception e){
            throw new RuntimeException(e);
        }
        return rows.iterator();
    }
}

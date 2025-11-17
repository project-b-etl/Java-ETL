package etl;

import etl.extract.MysqlExtractor;
import etl.transform.Transformer;
import etl.transform.Transformer.TargetTable;

import java.util.List;
import java.util.Map;

public class EtlApp {
    public static void main(String[] args) {
        // 1. Extract
        var extractor = new MysqlExtractor();
        var raw = extractor.extractAll();

        // 2. Transform
        var transformer = new Transformer();
        Map<TargetTable, List<etl.transform.Row>> ready = transformer.transform(raw);

        // 3. (No Load) – just print row counts
        ready.forEach((t, rows) ->
                System.out.printf("%s → %d rows ready for load%n", t, rows.size()));

        // TODO: wire your own Loader here and push 'ready' into Postgres
    }
}
package etl.transform;

import etl.extract.TableMeta;

import java.util.*;
import java.util.stream.Collectors;

public class Transformer {

    public enum TargetTable {
        TRACK, CUSTOMER, MEDIATYPE, GENRE
    }

    public Map<TargetTable, List<Row>> transform(Map<TableMeta, List<Map<String,Object>>> raw) {
        Map<TargetTable, List<Row>> out = new EnumMap<>(TargetTable.class);
        raw.forEach((tbl, rows) -> {
            TargetTable target = TargetTable.valueOf(tbl.name());
            List<Row> transformed = rows.stream()
                    .map(this::clean)
                    .map(Row::new)
                    .collect(Collectors.toList());
            out.put(target, transformed);
        });
        return out;
    }

    /* place any column-level rules here */
    private Map<String,Object> clean(Map<String,Object> rawRow) {
        // example: trim strings
        rawRow.replaceAll((k,v) -> (v instanceof String) ? ((String) v).trim() : v);
        return rawRow;
    }
}
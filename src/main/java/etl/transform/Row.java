package etl.transform;

import java.util.Map;

public final class Row {
    private final Map<String,Object> data;
    public Row(Map<String,Object> data){ this.data = Map.copyOf(data); }
    public Map<String,Object> getData(){ return data; }
    @Override public String toString(){ return data.toString(); }
}
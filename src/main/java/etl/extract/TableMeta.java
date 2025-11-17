package etl.extract;

public enum TableMeta {
    TRACK("Track"),
    CUSTOMER("Customer"),
    MEDIATYPE("MediaType"),
    GENRE("Genre");

    private final String tableName;
    TableMeta(String tableName){ this.tableName = tableName; }
    public String tableName(){ return tableName; }
}
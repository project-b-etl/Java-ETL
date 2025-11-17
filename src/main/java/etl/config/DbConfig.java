package etl.config;

public final class DbConfig {
    private DbConfig(){}

    public static final String MYSQL_URL      = "jdbc:mysql://localhost:3306/qualifyyou?allowPublicKeyRetrieval=true&useSSL=false";
    public static final String MYSQL_USER     = "dev";
    public static final String MYSQL_PASSWORD = "SuperStrong@DefPass789";

    public static final String PG_URL         = "jdbc:postgresql://localhost:5432/kestra";
    public static final String PG_USER        = "kestra";
    public static final String PG_PASSWORD    = "SuperStrongPGpass123!";
}
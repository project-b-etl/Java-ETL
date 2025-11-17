package etl.util;

import java.sql.*;

public final class JdbcUtil {
    private JdbcUtil(){}

    public static void closeQuietly(AutoCloseable c) {
        if (c != null) try { c.close(); } catch (Exception ignored) {}
    }
}
package etl.extract;

import etl.config.DbConfig;
import etl.util.JdbcUtil;

import java.sql.*;
import java.util.*;

public class MysqlExtractor {

    public Map<TableMeta, List<Map<String,Object>>> extractAll() {
        Map<TableMeta, List<Map<String,Object>>> bucket = new EnumMap<>(TableMeta.class);
        try (Connection cn = DriverManager.getConnection(DbConfig.MYSQL_URL,
                DbConfig.MYSQL_USER,
                DbConfig.MYSQL_PASSWORD)) {
            for (TableMeta t : TableMeta.values()) {
                bucket.put(t, extractTable(cn, t.tableName()));
            }
        } catch (SQLException ex) {
            throw new RuntimeException("Extract failed", ex);
        }
        return bucket;
    }

    private List<Map<String,Object>> extractTable(Connection cn, String table) throws SQLException {
        List<Map<String,Object>> rows = new ArrayList<>();
        String sql = "SELECT * FROM " + table;
        try (Statement st = cn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            ResultSetMetaData md = rs.getMetaData();
            int cols = md.getColumnCount();
            while (rs.next()) {
                Map<String,Object> row = new LinkedHashMap<>();
                for (int i = 1; i <= cols; i++) {
                    row.put(md.getColumnLabel(i), rs.getObject(i));
                }
                rows.add(row);
            }
        }
        return rows;
    }
}
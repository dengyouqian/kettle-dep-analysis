package com.cmbc.dep.service;

import com.cmbc.dep.dto.DependencyRow;
import org.springframework.core.io.ClassPathResource;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.util.List;

@Service
public class DependencyChainService {

    private static final String SQL_LOCATION = "sql/dependency-chain.sql";

    private final NamedParameterJdbcTemplate jdbcTemplate;

    private final String sql;

    public DependencyChainService(NamedParameterJdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
        this.sql = loadSql();
    }

    /**
     * 查询指定监控日期（以及可选实例/流程）的依赖链数据。
     *
     * @param date 监控日期 yyyy-MM-dd，为空时取当天
     * @param flow 流程代码，可选
     * @param inst 实例代码，可选
     */
    public List<DependencyRow> queryDependencyChain(LocalDate date, String flow, String inst) {
        LocalDate monitorDate = date == null ? LocalDate.now() : date;
        Timestamp startDate = Timestamp.valueOf(monitorDate.atStartOfDay());
        Timestamp endDate = Timestamp.valueOf(monitorDate.plusDays(1).atStartOfDay());

        MapSqlParameterSource params = new MapSqlParameterSource();
        params.addValue("startDate", startDate);
        params.addValue("endDate", endDate);
        params.addValue("flow", normalize(flow));
        params.addValue("inst", normalize(inst));

        return jdbcTemplate.query(sql, params, new DependencyRowMapper());
    }

    private static String normalize(String value) {
        if (!StringUtils.hasText(value)) {
            return null;
        }
        return value.trim();
    }

    private static Integer toInteger(Object value) {
        if (value == null) {
            return null;
        }
        if (value instanceof Integer) {
            return (Integer) value;
        }
        if (value instanceof Number) {
            return Integer.valueOf(((Number) value).intValue());
        }
        String text = value.toString().trim();
        if (text.isEmpty()) {
            return null;
        }
        try {
            return Integer.valueOf(Integer.parseInt(text));
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private static String loadSql() {
        ClassPathResource resource = new ClassPathResource(SQL_LOCATION);
        StringBuilder builder = new StringBuilder();
        try (Reader reader = new InputStreamReader(resource.getInputStream(), StandardCharsets.UTF_8)) {
            char[] buffer = new char[4096];
            int read;
            while ((read = reader.read(buffer)) != -1) {
                builder.append(buffer, 0, read);
            }
        } catch (IOException e) {
            throw new IllegalStateException("无法读取 SQL 文件: " + SQL_LOCATION, e);
        }
        return builder.toString();
    }

    /**
     * 按列序号映射：SQL 中列别名为中文，按 1..13 取值以规避驱动编码差异。
     */
    private static final class DependencyRowMapper implements RowMapper<DependencyRow> {

        @Override
        public DependencyRow mapRow(ResultSet rs, int rowNum) throws SQLException {
            DependencyRow row = new DependencyRow();
            row.setInst(rs.getString(1));
            row.setFlow(rs.getString(2));
            row.setTask(rs.getString(3));
            row.setSjrq(rs.getString(4));
            row.setStatus(toInteger(rs.getObject(5)));
            row.setStart(rs.getString(6));
            row.setEnd(rs.getString(7));
            row.setDepInst(rs.getString(8));
            row.setDepFlow(rs.getString(9));
            row.setDepDate(rs.getString(10));
            row.setDepStatus(toInteger(rs.getObject(11)));
            row.setDepStart(rs.getString(12));
            row.setDepEnd(rs.getString(13));
            return row;
        }
    }
}

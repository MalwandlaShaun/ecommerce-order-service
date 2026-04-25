package com.example.ecommerce.repository;

import com.example.ecommerce.dto.report.TopSellingProductResponse;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public class ReportRepository {

    private final NamedParameterJdbcTemplate jdbcTemplate;

    public ReportRepository(NamedParameterJdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<TopSellingProductResponse> findTopSellingProducts(LocalDate startDate, LocalDate endDate, int limit) {
        LocalDateTime startDateTime = startDate.atStartOfDay();
        LocalDateTime endExclusive = endDate.plusDays(1).atStartOfDay();

        String sql = """
                SELECT
                    p.id AS product_id,
                    p.name AS product_name,
                    p.category AS category,
                    SUM(oi.quantity) AS total_quantity_sold
                FROM order_items oi
                INNER JOIN orders o ON o.id = oi.order_id
                INNER JOIN products p ON p.id = oi.product_id
                WHERE o.status = 'PLACED'
                  AND o.created_at >= :startDate
                  AND o.created_at < :endExclusive
                GROUP BY p.id, p.name, p.category
                ORDER BY total_quantity_sold DESC, p.name ASC
                LIMIT :limit
                """;

        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("startDate", Timestamp.valueOf(startDateTime))
                .addValue("endExclusive", Timestamp.valueOf(endExclusive))
                .addValue("limit", limit);

        return jdbcTemplate.query(sql, params, (rs, rowNum) ->
                new TopSellingProductResponse(
                        rs.getLong("product_id"),
                        rs.getString("product_name"),
                        rs.getString("category"),
                        rs.getLong("total_quantity_sold")
                )
        );
    }
}
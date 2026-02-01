package com.example.GoodH2Reads.model;


import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class BookRowMapper implements RowMapper<Book> {
    @Override
    public Book mapRow(ResultSet rs, int rowNum) throws SQLException{
        return new Book(
                rs.getInt("Id"),
                rs.getString("name"),
                rs.getString("imageUrl")
        );
    }
}

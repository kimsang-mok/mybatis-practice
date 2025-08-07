package com.kimsang.mybatispractice.typehandler;

import com.kimsang.mybatispractice.domain.PhoneNumber;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.type.BaseTypeHandler;
import org.apache.ibatis.type.JdbcType;

import java.sql.CallableStatement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

@Slf4j
public class PhoneTypeHandler extends BaseTypeHandler<PhoneNumber> {
  @Override
  public void setNonNullParameter(PreparedStatement ps, int i, PhoneNumber parameter, JdbcType jdbcType) throws SQLException {
    ps.setString(i, parameter.getAsString());
  }

  @Override
  public PhoneNumber getNullableResult(ResultSet rs, String columnName) throws SQLException {
    var result = new PhoneNumber(rs.getString(columnName));
    log.info("Phone number {}", result.getNumber());
    return result;
  }

  @Override
  public PhoneNumber getNullableResult(ResultSet rs, int columnIndex) throws SQLException {
    return new PhoneNumber(rs.getString(columnIndex));
  }

  @Override
  public PhoneNumber getNullableResult(CallableStatement cs, int
      columnIndex)
      throws SQLException {
    return new PhoneNumber(cs.getString(columnIndex));
  }
}

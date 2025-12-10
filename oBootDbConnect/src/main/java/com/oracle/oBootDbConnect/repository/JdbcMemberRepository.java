package com.oracle.oBootDbConnect.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import javax.sql.DataSource;
import org.springframework.jdbc.datasource.DataSourceUtils;
import org.springframework.stereotype.Repository;

import com.oracle.oBootDbConnect.domain.Member7;

// @Repository
public class JdbcMemberRepository implements MemberRepository {
	
	// JDBC (Java DataBase Connectivity)  사용	
	private final DataSource dataSource;
	
	public JdbcMemberRepository(DataSource dataSource) {
		this.dataSource = dataSource;
	}

	private Connection getConnection() {
		Connection connection = DataSourceUtils.getConnection(dataSource);
		return connection;
	}
	
	@Override
	public Member7 save(Member7 member7) {
		Connection connection = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
	    String sql = "insert into member7(id,name) values(member7_seq.nextval,?)";
	    System.out.println("JdbcMemberRepository sql->"+sql);
	    try {
			connection = getConnection();
			pstmt = connection.prepareStatement(sql);
			pstmt.setString(1, member7.getName());
			int affectedRows = pstmt.executeUpdate();
			if (affectedRows == 0) {
				throw new RuntimeException("저장 실패!"); // 저장 실패
			}
			// System.out.println("JdbcMemberRepository save member7->" + member7);
			return member7;
		} catch (Exception e) {
			throw new RuntimeException(e);
		} finally {
			try {
				if (rs != null)
					rs.close();
				if (pstmt != null)
					pstmt.close();
				if (connection != null)
					DataSourceUtils.releaseConnection(connection, dataSource);
			} catch (Exception e) {
				throw new RuntimeException(e);
			}
	    	
	    }

	}

	@Override
	public List<Member7> findAll() {
		   Connection conn = null;
		   PreparedStatement pstmt = null;
		   ResultSet rs = null;
	       String sql = "select * from member7";
		   try {
			   List<Member7> members = new ArrayList<>();
			   conn = getConnection();
	           pstmt = conn.prepareStatement(sql);
	           rs = pstmt.executeQuery();
	           while(rs.next()) {
	               Member7 member = new Member7();
	               member.setId(rs.getLong("id"));
	               member.setName(rs.getString("name"));
	               members.add(member);
	           }
			   return members;
			   
			} catch (Exception e) {
	            throw new IllegalStateException(e);
	         } finally {
	     		try {
					if (rs != null)
						rs.close();
					if (pstmt != null)
						pstmt.close();
					if (conn != null)
						conn.close();
				} catch (Exception e) {
					throw new RuntimeException(e);
				}
	        }		
		}

}

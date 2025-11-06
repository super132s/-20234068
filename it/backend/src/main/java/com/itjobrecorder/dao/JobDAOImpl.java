package com.itjobrecorder.dao;

import com.itjobrecorder.model.Job;

import java.sql.*;
import java.util.*;

/**
 * 岗位数据访问实现类
 */
public class JobDAOImpl implements JobDAO {
    // 数据库连接参数
    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";
    private static final String URL = "jdbc:mysql://localhost:3306/itjobdb?useSSL=false&serverTimezone=UTC&characterEncoding=utf8";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "123456";
    
    // 获取数据库连接
    private Connection getConnection() throws SQLException, ClassNotFoundException {
        Class.forName(DRIVER);
        return DriverManager.getConnection(URL, USERNAME, PASSWORD);
    }
    
    // 关闭资源
    private void closeResources(Connection conn, Statement stmt, ResultSet rs) {
        try {
            if (rs != null) rs.close();
            if (stmt != null) stmt.close();
            if (conn != null) conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    @Override
    public int insert(Job job) {
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        
        try {
            conn = getConnection();
            String sql = "INSERT INTO job (company_name, job_name, salary_range, location, job_type, " +
                         "requirements, description, contact_info, create_time, update_time) " +
                         "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
            
            stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            stmt.setString(1, job.getCompanyName());
            stmt.setString(2, job.getJobName());
            stmt.setString(3, job.getSalaryRange());
            stmt.setString(4, job.getLocation());
            stmt.setString(5, job.getJobType());
            stmt.setString(6, job.getRequirements());
            stmt.setString(7, job.getDescription());
            stmt.setString(8, job.getContactInfo());
            stmt.setTimestamp(9, job.getCreateTime() != null ? new Timestamp(job.getCreateTime().getTime()) : new Timestamp(System.currentTimeMillis()));
            stmt.setTimestamp(10, job.getUpdateTime() != null ? new Timestamp(job.getUpdateTime().getTime()) : new Timestamp(System.currentTimeMillis()));
            
            int rows = stmt.executeUpdate();
            
            // 获取生成的ID
            if (rows > 0) {
                rs = stmt.getGeneratedKeys();
                if (rs.next()) {
                    job.setId(rs.getInt(1));
                }
            }
            
            return rows;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        } finally {
            closeResources(conn, stmt, rs);
        }
    }
    
    @Override
    public int deleteById(Integer id) {
        Connection conn = null;
        PreparedStatement stmt = null;
        
        try {
            conn = getConnection();
            String sql = "DELETE FROM job WHERE id = ?";
            stmt = conn.prepareStatement(sql);
            stmt.setInt(1, id);
            
            return stmt.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        } finally {
            closeResources(conn, stmt, null);
        }
    }
    
    @Override
    public int update(Job job) {
        Connection conn = null;
        PreparedStatement stmt = null;
        
        try {
            conn = getConnection();
            String sql = "UPDATE job SET company_name = ?, job_name = ?, salary_range = ?, location = ?, " +
                         "job_type = ?, requirements = ?, description = ?, contact_info = ?, update_time = ? " +
                         "WHERE id = ?";
            
            stmt = conn.prepareStatement(sql);
            stmt.setString(1, job.getCompanyName());
            stmt.setString(2, job.getJobName());
            stmt.setString(3, job.getSalaryRange());
            stmt.setString(4, job.getLocation());
            stmt.setString(5, job.getJobType());
            stmt.setString(6, job.getRequirements());
            stmt.setString(7, job.getDescription());
            stmt.setString(8, job.getContactInfo());
            stmt.setTimestamp(9, new Timestamp(System.currentTimeMillis()));
            stmt.setInt(10, job.getId());
            
            return stmt.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        } finally {
            closeResources(conn, stmt, null);
        }
    }
    
    @Override
    public Job selectById(Integer id) {
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        
        try {
            conn = getConnection();
            String sql = "SELECT * FROM job WHERE id = ?";
            stmt = conn.prepareStatement(sql);
            stmt.setInt(1, id);
            
            rs = stmt.executeQuery();
            if (rs.next()) {
                return mapResultSetToJob(rs);
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            closeResources(conn, stmt, rs);
        }
    }
    
    @Override
    public List<Job> selectAll() {
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;
        List<Job> jobList = new ArrayList<>();
        
        try {
            conn = getConnection();
            String sql = "SELECT * FROM job ORDER BY create_time DESC";
            stmt = conn.createStatement();
            rs = stmt.executeQuery(sql);
            
            while (rs.next()) {
                jobList.add(mapResultSetToJob(rs));
            }
            return jobList;
        } catch (Exception e) {
            e.printStackTrace();
            return jobList;
        } finally {
            closeResources(conn, stmt, rs);
        }
    }
    
    @Override
    public List<Job> selectByCondition(Map<String, Object> params) {
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        List<Job> jobList = new ArrayList<>();
        
        try {
            conn = getConnection();
            StringBuilder sql = new StringBuilder("SELECT * FROM job WHERE 1=1");
            List<Object> paramList = new ArrayList<>();
            
            // 构建查询条件
            if (params != null) {
                if (params.containsKey("companyName") && params.get("companyName") != null) {
                    sql.append(" AND company_name LIKE ?");
                    paramList.add("%" + params.get("companyName") + "%");
                }
                if (params.containsKey("jobName") && params.get("jobName") != null) {
                    sql.append(" AND job_name LIKE ?");
                    paramList.add("%" + params.get("jobName") + "%");
                }
                if (params.containsKey("location") && params.get("location") != null) {
                    sql.append(" AND location LIKE ?");
                    paramList.add("%" + params.get("location") + "%");
                }
                if (params.containsKey("jobType") && params.get("jobType") != null && !params.get("jobType").toString().isEmpty()) {
                    sql.append(" AND job_type = ?");
                    paramList.add(params.get("jobType"));
                }
            }
            
            sql.append(" ORDER BY create_time DESC");
            
            stmt = conn.prepareStatement(sql.toString());
            for (int i = 0; i < paramList.size(); i++) {
                stmt.setObject(i + 1, paramList.get(i));
            }
            
            rs = stmt.executeQuery();
            while (rs.next()) {
                jobList.add(mapResultSetToJob(rs));
            }
            
            return jobList;
        } catch (Exception e) {
            e.printStackTrace();
            return jobList;
        } finally {
            closeResources(conn, stmt, rs);
        }
    }
    
    // 将结果集映射为Job对象
    private Job mapResultSetToJob(ResultSet rs) throws SQLException {
        Job job = new Job();
        job.setId(rs.getInt("id"));
        job.setCompanyName(rs.getString("company_name"));
        job.setJobName(rs.getString("job_name"));
        job.setSalaryRange(rs.getString("salary_range"));
        job.setLocation(rs.getString("location"));
        job.setJobType(rs.getString("job_type"));
        job.setRequirements(rs.getString("requirements"));
        job.setDescription(rs.getString("description"));
        job.setContactInfo(rs.getString("contact_info"));
        job.setCreateTime(rs.getTimestamp("create_time"));
        job.setUpdateTime(rs.getTimestamp("update_time"));
        return job;
    }
}
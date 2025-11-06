package com.itjobrecorder.service;

import com.itjobrecorder.dao.JobDAO;
import com.itjobrecorder.dao.JobDAOImpl;
import com.itjobrecorder.model.Job;

import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * 岗位业务逻辑实现类
 */
public class JobServiceImpl implements JobService {
    private JobDAO jobDAO = new JobDAOImpl();
    
    @Override
    public boolean addJob(Job job) {
        // 数据验证
        if (!validateJobData(job)) {
            return false;
        }
        
        // 设置创建和更新时间
        Date now = new Date();
        job.setCreateTime(now);
        job.setUpdateTime(now);
        
        // 调用DAO层添加数据
        int rows = jobDAO.insert(job);
        return rows > 0;
    }
    
    @Override
    public boolean deleteJob(Integer id) {
        // 验证ID是否有效
        if (id == null || id <= 0) {
            return false;
        }
        
        // 检查岗位是否存在
        Job job = jobDAO.selectById(id);
        if (job == null) {
            return false;
        }
        
        // 调用DAO层删除数据
        int rows = jobDAO.deleteById(id);
        return rows > 0;
    }
    
    @Override
    public boolean updateJob(Job job) {
        // 验证ID是否有效
        if (job.getId() == null || job.getId() <= 0) {
            return false;
        }
        
        // 检查岗位是否存在
        Job existingJob = jobDAO.selectById(job.getId());
        if (existingJob == null) {
            return false;
        }
        
        // 数据验证
        if (!validateJobData(job)) {
            return false;
        }
        
        // 设置更新时间
        job.setUpdateTime(new Date());
        
        // 保留原有的创建时间
        job.setCreateTime(existingJob.getCreateTime());
        
        // 调用DAO层更新数据
        int rows = jobDAO.update(job);
        return rows > 0;
    }
    
    @Override
    public Job getJobById(Integer id) {
        if (id == null || id <= 0) {
            return null;
        }
        return jobDAO.selectById(id);
    }
    
    @Override
    public List<Job> getAllJobs() {
        return jobDAO.selectAll();
    }
    
    @Override
    public List<Job> searchJobs(Map<String, Object> params) {
        return jobDAO.selectByCondition(params);
    }
    
    /**
     * 验证岗位数据的有效性
     * @param job 岗位对象
     * @return 是否有效
     */
    private boolean validateJobData(Job job) {
        // 必填字段验证
        if (job == null) {
            return false;
        }
        
        if (job.getCompanyName() == null || job.getCompanyName().trim().isEmpty()) {
            return false;
        }
        
        if (job.getJobName() == null || job.getJobName().trim().isEmpty()) {
            return false;
        }
        
        if (job.getSalaryRange() == null || job.getSalaryRange().trim().isEmpty()) {
            return false;
        }
        
        if (job.getLocation() == null || job.getLocation().trim().isEmpty()) {
            return false;
        }
        
        // 字段长度验证
        if (job.getCompanyName().length() > 100) {
            return false;
        }
        
        if (job.getJobName().length() > 100) {
            return false;
        }
        
        if (job.getSalaryRange().length() > 50) {
            return false;
        }
        
        if (job.getLocation().length() > 50) {
            return false;
        }
        
        if (job.getJobType() != null && job.getJobType().length() > 50) {
            return false;
        }
        
        if (job.getRequirements() != null && job.getRequirements().length() > 2000) {
            return false;
        }
        
        if (job.getDescription() != null && job.getDescription().length() > 2000) {
            return false;
        }
        
        if (job.getContactInfo() != null && job.getContactInfo().length() > 200) {
            return false;
        }
        
        return true;
    }
}
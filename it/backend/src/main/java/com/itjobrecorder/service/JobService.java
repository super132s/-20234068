package com.itjobrecorder.service;

import com.itjobrecorder.model.Job;

import java.util.List;
import java.util.Map;

/**
 * 岗位业务逻辑接口
 */
public interface JobService {
    /**
     * 添加岗位
     * @param job 岗位对象
     * @return 是否添加成功
     */
    boolean addJob(Job job);
    
    /**
     * 删除岗位
     * @param id 岗位ID
     * @return 是否删除成功
     */
    boolean deleteJob(Integer id);
    
    /**
     * 更新岗位
     * @param job 岗位对象
     * @return 是否更新成功
     */
    boolean updateJob(Job job);
    
    /**
     * 获取岗位详情
     * @param id 岗位ID
     * @return 岗位对象
     */
    Job getJobById(Integer id);
    
    /**
     * 获取所有岗位
     * @return 岗位列表
     */
    List<Job> getAllJobs();
    
    /**
     * 按条件查询岗位
     * @param params 查询参数
     * @return 岗位列表
     */
    List<Job> searchJobs(Map<String, Object> params);
}
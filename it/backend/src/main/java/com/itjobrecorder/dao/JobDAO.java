package com.itjobrecorder.dao;

import com.itjobrecorder.model.Job;

import java.util.List;
import java.util.Map;

/**
 * 岗位数据访问接口
 */
public interface JobDAO {
    /**
     * 添加岗位信息
     * @param job 岗位对象
     * @return 受影响的行数
     */
    int insert(Job job);
    
    /**
     * 根据ID删除岗位
     * @param id 岗位ID
     * @return 受影响的行数
     */
    int deleteById(Integer id);
    
    /**
     * 更新岗位信息
     * @param job 岗位对象
     * @return 受影响的行数
     */
    int update(Job job);
    
    /**
     * 根据ID查询岗位
     * @param id 岗位ID
     * @return 岗位对象
     */
    Job selectById(Integer id);
    
    /**
     * 查询所有岗位
     * @return 岗位列表
     */
    List<Job> selectAll();
    
    /**
     * 根据条件查询岗位
     * @param params 查询参数
     * @return 岗位列表
     */
    List<Job> selectByCondition(Map<String, Object> params);
}
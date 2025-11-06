package com.itjobrecorder.model;

import java.util.Date;

/**
 * 岗位信息实体类
 */
public class Job {
    private Integer id;          // 岗位ID
    private String companyName;  // 企业名称
    private String jobName;      // 岗位名称
    private String salaryRange;  // 薪资范围
    private String location;     // 工作地点
    private String jobType;      // 岗位类型
    private String requirements; // 岗位要求
    private String description;  // 岗位描述
    private String contactInfo;  // 联系方式
    private Date createTime;     // 创建时间
    private Date updateTime;     // 更新时间
    
    // 无参构造函数
    public Job() {
    }
    
    // 有参构造函数
    public Job(Integer id, String companyName, String jobName, String salaryRange, 
               String location, String jobType, String requirements, String description, 
               String contactInfo, Date createTime, Date updateTime) {
        this.id = id;
        this.companyName = companyName;
        this.jobName = jobName;
        this.salaryRange = salaryRange;
        this.location = location;
        this.jobType = jobType;
        this.requirements = requirements;
        this.description = description;
        this.contactInfo = contactInfo;
        this.createTime = createTime;
        this.updateTime = updateTime;
    }
    
    // Getter和Setter方法
    public Integer getId() {
        return id;
    }
    
    public void setId(Integer id) {
        this.id = id;
    }
    
    public String getCompanyName() {
        return companyName;
    }
    
    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }
    
    public String getJobName() {
        return jobName;
    }
    
    public void setJobName(String jobName) {
        this.jobName = jobName;
    }
    
    public String getSalaryRange() {
        return salaryRange;
    }
    
    public void setSalaryRange(String salaryRange) {
        this.salaryRange = salaryRange;
    }
    
    public String getLocation() {
        return location;
    }
    
    public void setLocation(String location) {
        this.location = location;
    }
    
    public String getJobType() {
        return jobType;
    }
    
    public void setJobType(String jobType) {
        this.jobType = jobType;
    }
    
    public String getRequirements() {
        return requirements;
    }
    
    public void setRequirements(String requirements) {
        this.requirements = requirements;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public String getContactInfo() {
        return contactInfo;
    }
    
    public void setContactInfo(String contactInfo) {
        this.contactInfo = contactInfo;
    }
    
    public Date getCreateTime() {
        return createTime;
    }
    
    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }
    
    public Date getUpdateTime() {
        return updateTime;
    }
    
    public void setUpdateTime(Date updateTime) {
        this.updateTime = updateTime;
    }
    
    @Override
    public String toString() {
        return "Job{" +
                "id=" + id +
                ", companyName='" + companyName + '\'' +
                ", jobName='" + jobName + '\'' +
                ", salaryRange='" + salaryRange + '\'' +
                ", location='" + location + '\'' +
                ", jobType='" + jobType + '\'' +
                ", createTime=" + createTime +
                '}';
    }
}
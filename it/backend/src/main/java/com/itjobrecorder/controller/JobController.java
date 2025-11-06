package com.itjobrecorder.controller;

import com.itjobrecorder.model.Job;
import com.itjobrecorder.service.JobService;
import com.itjobrecorder.service.JobServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 岗位信息控制器
 */
@WebServlet("/api/job/*")
public class JobController extends HttpServlet {
    private JobService jobService = new JobServiceImpl();
    
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String pathInfo = req.getPathInfo();
        
        if (pathInfo == null || "/".equals(pathInfo)) {
            // 获取所有岗位或搜索岗位
            handleGetJobs(req, resp);
        } else {
            // 获取指定ID的岗位
            String idStr = pathInfo.substring(1);
            try {
                Integer id = Integer.parseInt(idStr);
                handleGetJobById(id, resp);
            } catch (NumberFormatException e) {
                sendError(resp, 400, "无效的岗位ID");
            }
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // 添加岗位
        Job job = parseJobFromRequest(req);
        if (job == null) {
            sendError(resp, 400, "请求参数无效");
            return;
        }
        
        boolean success = jobService.addJob(job);
        if (success) {
            sendJson(resp, "{\"success\":true, \"message\":\"岗位添加成功\", \"data\":{\"id\":\"" + job.getId() + "\"}}");
        } else {
            sendError(resp, 500, "岗位添加失败");
        }
    }
    
    @Override
    protected void doPut(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // 更新岗位
        String pathInfo = req.getPathInfo();
        if (pathInfo == null || "/".equals(pathInfo)) {
            sendError(resp, 400, "缺少岗位ID");
            return;
        }
        
        String idStr = pathInfo.substring(1);
        try {
            Integer id = Integer.parseInt(idStr);
            Job job = parseJobFromRequest(req);
            if (job == null) {
                sendError(resp, 400, "请求参数无效");
                return;
            }
            job.setId(id);
            
            boolean success = jobService.updateJob(job);
            if (success) {
                sendJson(resp, "{\"success\":true, \"message\":\"岗位更新成功\"}");
            } else {
                sendError(resp, 500, "岗位更新失败");
            }
        } catch (NumberFormatException e) {
            sendError(resp, 400, "无效的岗位ID");
        }
    }
    
    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // 删除岗位
        String pathInfo = req.getPathInfo();
        if (pathInfo == null || "/".equals(pathInfo)) {
            sendError(resp, 400, "缺少岗位ID");
            return;
        }
        
        String idStr = pathInfo.substring(1);
        try {
            Integer id = Integer.parseInt(idStr);
            boolean success = jobService.deleteJob(id);
            if (success) {
                sendJson(resp, "{\"success\":true, \"message\":\"岗位删除成功\"}");
            } else {
                sendError(resp, 500, "岗位删除失败");
            }
        } catch (NumberFormatException e) {
            sendError(resp, 400, "无效的岗位ID");
        }
    }
    
    /**
     * 处理获取所有岗位的请求
     */
    private void handleGetJobs(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        // 检查是否有搜索参数
        String companyName = req.getParameter("companyName");
        String jobName = req.getParameter("jobName");
        String location = req.getParameter("location");
        String jobType = req.getParameter("jobType");
        
        Map<String, Object> params = new HashMap<>();
        if (companyName != null && !companyName.isEmpty()) {
            params.put("companyName", companyName);
        }
        if (jobName != null && !jobName.isEmpty()) {
            params.put("jobName", jobName);
        }
        if (location != null && !location.isEmpty()) {
            params.put("location", location);
        }
        if (jobType != null && !jobType.isEmpty()) {
            params.put("jobType", jobType);
        }
        
        List<Job> jobs;
        if (params.isEmpty()) {
            jobs = jobService.getAllJobs();
        } else {
            jobs = jobService.searchJobs(params);
        }
        
        // 转换为JSON
        StringBuilder jsonBuilder = new StringBuilder();
        jsonBuilder.append("{\"success\":true, \"data\":[");
        
        for (int i = 0; i < jobs.size(); i++) {
            Job job = jobs.get(i);
            jsonBuilder.append("{");
            jsonBuilder.append(\"id\":\").append(job.getId()).append(\"\,");
            jsonBuilder.append(\"companyName\":\").append(escapeJson(job.getCompanyName())).append(\"\,");
            jsonBuilder.append(\"jobName\":\").append(escapeJson(job.getJobName())).append(\"\,");
            jsonBuilder.append(\"salaryRange\":\").append(escapeJson(job.getSalaryRange())).append(\"\,");
            jsonBuilder.append(\"location\":\").append(escapeJson(job.getLocation())).append(\"\,");
            jsonBuilder.append(\"jobType\":\").append(job.getJobType() != null ? escapeJson(job.getJobType()) : "").append(\"\,");
            jsonBuilder.append(\"requirements\":\").append(job.getRequirements() != null ? escapeJson(job.getRequirements()) : "").append(\"\,");
            jsonBuilder.append(\"description\":\").append(job.getDescription() != null ? escapeJson(job.getDescription()) : "").append(\"\,");
            jsonBuilder.append(\"contactInfo\":\").append(job.getContactInfo() != null ? escapeJson(job.getContactInfo()) : "").append(\"\,");
            jsonBuilder.append(\"createTime\":\").append(job.getCreateTime() != null ? job.getCreateTime().getTime() : "").append(\"\,");
            jsonBuilder.append(\"updateTime\":\").append(job.getUpdateTime() != null ? job.getUpdateTime().getTime() : "").append(\"\");
            jsonBuilder.append("}");
            
            if (i < jobs.size() - 1) {
                jsonBuilder.append(",");
            }
        }
        
        jsonBuilder.append("]}");
        sendJson(resp, jsonBuilder.toString());
    }
    
    /**
     * 处理根据ID获取岗位的请求
     */
    private void handleGetJobById(Integer id, HttpServletResponse resp) throws IOException {
        Job job = jobService.getJobById(id);
        if (job != null) {
            StringBuilder jsonBuilder = new StringBuilder();
            jsonBuilder.append("{\"success\":true, \"data\":{");
            jsonBuilder.append(\"id\":\").append(job.getId()).append(\"\,");
            jsonBuilder.append(\"companyName\":\").append(escapeJson(job.getCompanyName())).append(\"\,");
            jsonBuilder.append(\"jobName\":\").append(escapeJson(job.getJobName())).append(\"\,");
            jsonBuilder.append(\"salaryRange\":\").append(escapeJson(job.getSalaryRange())).append(\"\,");
            jsonBuilder.append(\"location\":\").append(escapeJson(job.getLocation())).append(\"\,");
            jsonBuilder.append(\"jobType\":\").append(job.getJobType() != null ? escapeJson(job.getJobType()) : "").append(\"\,");
            jsonBuilder.append(\"requirements\":\").append(job.getRequirements() != null ? escapeJson(job.getRequirements()) : "").append(\"\,");
            jsonBuilder.append(\"description\":\").append(job.getDescription() != null ? escapeJson(job.getDescription()) : "").append(\"\,");
            jsonBuilder.append(\"contactInfo\":\").append(job.getContactInfo() != null ? escapeJson(job.getContactInfo()) : "").append(\"\,");
            jsonBuilder.append(\"createTime\":\").append(job.getCreateTime() != null ? job.getCreateTime().getTime() : "").append(\"\,");
            jsonBuilder.append(\"updateTime\":\").append(job.getUpdateTime() != null ? job.getUpdateTime().getTime() : "").append(\"\");
            jsonBuilder.append("}}");
            sendJson(resp, jsonBuilder.toString());
        } else {
            sendError(resp, 404, "岗位不存在");
        }
    }
    
    /**
     * 从请求中解析Job对象
     */
    private Job parseJobFromRequest(HttpServletRequest req) throws IOException {
        StringBuilder jsonBuilder = new StringBuilder();
        BufferedReader reader = req.getReader();
        String line;
        while ((line = reader.readLine()) != null) {
            jsonBuilder.append(line);
        }
        
        String json = jsonBuilder.toString();
        // 简单的JSON解析
        try {
            Job job = new Job();
            
            // 提取各字段值
            job.setCompanyName(extractField(json, "companyName"));
            job.setJobName(extractField(json, "jobName"));
            job.setSalaryRange(extractField(json, "salaryRange"));
            job.setLocation(extractField(json, "location"));
            job.setJobType(extractField(json, "jobType"));
            job.setRequirements(extractField(json, "requirements"));
            job.setDescription(extractField(json, "description"));
            job.setContactInfo(extractField(json, "contactInfo"));
            
            return job;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    /**
     * 从JSON字符串中提取字段值
     */
    private String extractField(String json, String fieldName) {
        String searchKey = '"' + fieldName + '":"';
        int startIndex = json.indexOf(searchKey);
        if (startIndex == -1) {
            return null;
        }
        
        startIndex += searchKey.length();
        int endIndex = json.indexOf('"', startIndex);
        
        // 处理转义的引号
        while (endIndex != -1 && json.charAt(endIndex - 1) == '\\') {
            endIndex = json.indexOf('"', endIndex + 1);
        }
        
        if (endIndex == -1) {
            return null;
        }
        
        return json.substring(startIndex, endIndex);
    }
    
    /**
     * 发送JSON响应
     */
    private void sendJson(HttpServletResponse resp, String json) throws IOException {
        resp.setContentType("application/json; charset=UTF-8");
        PrintWriter out = resp.getWriter();
        out.print(json);
        out.flush();
    }
    
    /**
     * 发送错误响应
     */
    private void sendError(HttpServletResponse resp, int status, String message) throws IOException {
        resp.setStatus(status);
        resp.setContentType("application/json; charset=UTF-8");
        PrintWriter out = resp.getWriter();
        out.print("{\"success\":false, \"message\":\"" + escapeJson(message) + "\"}");
        out.flush();
    }
    
    /**
     * 转义JSON字符串中的特殊字符
     */
    private String escapeJson(String str) {
        if (str == null) return "";
        return str.replace("\\", "\\\\")
                 .replace("\"", "\\\"")
                 .replace("\n", "\\n")
                 .replace("\r", "\\r")
                 .replace("\t", "\\t");
    }
}
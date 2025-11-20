package com.ch.ebusiness.entity;

import java.util.Date;

public class OperateLog {
    private Integer id;
    private Integer adminId;
    private String operation;
    private String detail;
    private Date createTime;
    // 关联管理员名称（非数据库字段）
    private String adminName;

    public OperateLog() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getAdminId() {
        return adminId;
    }

    public void setAdminId(Integer adminId) {
        this.adminId = adminId;
    }

    public String getOperation() {
        return operation;
    }

    public void setOperation(String operation) {
        this.operation = operation;
    }

    public String getDetail() {
        return detail;
    }

    public void setDetail(String detail) {
        this.detail = detail;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public String getAdminName() {
        return adminName;
    }

    public void setAdminName(String adminName) {
        this.adminName = adminName;
    }

    @Override
    public String toString() {
        return "OperateLog{" +
                "id=" + id +
                ", adminId=" + adminId +
                ", operation='" + operation + '\'' +
                ", detail='" + detail + '\'' +
                ", createTime=" + createTime +
                ", adminName='" + adminName + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        OperateLog that = (OperateLog) o;
        return id != null ? id.equals(that.id) : that.id == null;
    }

    @Override
    public int hashCode() {
        return id != null ? id.hashCode() : 0;
    }
}
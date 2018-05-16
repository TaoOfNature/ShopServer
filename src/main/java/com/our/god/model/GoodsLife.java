package com.our.god.model;

public class GoodsLife {
    private String lifeId;

    private String enterTime;

    private String outputTime;

    private String lifeTime;

    private String endTime;

    private String gid;

    private String sid;

    private String pid;

    private String isclosed;

    public String getLifeId() {
        return lifeId;
    }

    public void setLifeId(String lifeId) {
        this.lifeId = lifeId == null ? "" : lifeId.trim();
    }

    public String getEnterTime() {
        return enterTime;
    }

    public void setEnterTime(String enterTime) {
        this.enterTime = enterTime == null ? "" : enterTime.trim();
    }

    public String getOutputTime() {
        return outputTime;
    }

    public void setOutputTime(String outputTime) {
        this.outputTime = outputTime == null ? "" : outputTime.trim();
    }

    public String getLifeTime() {
        return lifeTime;
    }

    public void setLifeTime(String lifeTime) {
        this.lifeTime = lifeTime == null ? "" : lifeTime.trim();
    }

    public String getEndTime() {
        return endTime;
    }

    public void setEndTime(String endTime) {
        this.endTime = endTime == null ? "" : endTime.trim();
    }

    public String getGid() {
        return gid;
    }

    public void setGid(String gid) {
        this.gid = gid == null ? "" : gid.trim();
    }

    public String getSid() {
        return sid;
    }

    public void setSid(String sid) {
        this.sid = sid == null ? "" : sid.trim();
    }

    public String getPid() {
        return pid;
    }

    public void setPid(String pid) {
        this.pid = pid == null ? "" : pid.trim();
    }

    public String getIsclosed() {
        return isclosed;
    }

    public void setIsclosed(String isclosed) {
        this.isclosed = isclosed == null ? "" : isclosed.trim();
    }
}
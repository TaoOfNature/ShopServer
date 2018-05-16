package com.our.god.model;

public class Opinion {
    private String opinionId;

    private String opinion;

    private String ophone;

    private String oname;

    private String otime;

    public Opinion(String opinionId, String opinion, String ophone, String oname, String otime) {
        this.opinionId = opinionId;
        this.opinion = opinion;
        this.ophone = ophone;
        this.oname = oname;
        this.otime = otime;
    }

    public String getOpinionId() {
        return opinionId;
    }

    public void setOpinionId(String opinionId) {
        this.opinionId = opinionId == null ? "" : opinionId.trim();
    }

    public String getOpinion() {
        return opinion;
    }

    public void setOpinion(String opinion) {
        this.opinion = opinion == null ? "" : opinion.trim();
    }

    public String getOphone() {
        return ophone;
    }

    public void setOphone(String ophone) {
        this.ophone = ophone == null ? "" : ophone.trim();
    }

    public String getOname() {
        return oname;
    }

    public void setOname(String oname) {
        this.oname = oname == null ? "" : oname.trim();
    }

    public String getOtime() {
        return otime;
    }

    public void setOtime(String otime) {
        this.otime = otime;
    }
}
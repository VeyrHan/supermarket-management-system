package syh.study.java.dao.pojo;

public class SaveRecord {
    private int sid;
    private String vid;
    private String stime;
    private float smoney;
    private String uid;
    private Vip vip = new Vip();
    private User user = new User();

    public int getSid() {
        return sid;
    }

    public void setSid(int sid) {
        this.sid = sid;
    }

    public String getVid() {
        return vid;
    }

    public void setVid(String vid) {
        this.vid = vid;
    }

    public String getStime() {
        return stime;
    }

    public void setStime(String stime) {
        this.stime = stime;
    }

    public float getSmoney() {
        return smoney;
    }

    public void setSmoney(float smoney) {
        this.smoney = smoney;
    }

    public String getUid() {
        return uid;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    public void setVip(Vip vip) {
        this.vip = vip;
    }

    public Vip getVip() {
        return vip;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public User getUser() {
        return user;
    }
}

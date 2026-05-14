package syh.study.java.dao.pojo;

public class Stock {
    private String sid;
    private String productId;
    private String stime;
    private int samount;
    private float sprice;
    private int providerId;
    private Product product = new Product();
    private Provider provider = new Provider();

    public String getSid() {
        return sid;
    }

    public void setSid(String sid) {
        this.sid = sid;
    }

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public int getProviderId() {
        return providerId;
    }

    public void setProviderId(int providerId) {
        this.providerId = providerId;
    }

    public String getStime() {
        return stime;
    }

    public void setStime(String stime) {
        this.stime = stime;
    }

    public int getSamount() {
        return samount;
    }

    public void setSamount(int samount) {
        this.samount = samount;
    }

    public float getSprice() {
        return sprice;
    }

    public void setSprice(float sprice) {
        this.sprice = sprice;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public Provider getProvider() {
        return provider;
    }

    public void setProvider(Provider provider) {
        this.provider = provider;
    }

    @Override
    public String toString() {
        return "Stock [product=" + product + ", productId=" + productId
                + ", provider=" + provider + ", providerId=" + providerId
                + ", samount=" + samount + ", sid=" + sid + ", sprice="
                + sprice + ", stime=" + stime + "]";
    }
}

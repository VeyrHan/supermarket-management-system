package syh.study.java.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import syh.study.java.dao.SaleItemDao;
import syh.study.java.dao.db.DBUtil;
import syh.study.java.dao.pojo.Product;
import syh.study.java.dao.pojo.Sale;
import syh.study.java.dao.pojo.SaleItem;

public class SaleItemDaoImpl implements SaleItemDao {

    public int deleteToProduct(String product) {
        int i = 0;
        String sql = "delete from saleitem where pid=?";
        Connection conn = DBUtil.getConnection();
        PreparedStatement pstmt = null;
        try {
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, product);
            i = pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        try {
            pstmt.close();
            conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return i;
    }

    public int deleteToSale(String sale) {
        int i = 0;
        String sql = "delete from saleitem where saleId=?";
        Connection conn = DBUtil.getConnection();
        PreparedStatement pstmt = null;
        try {
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, sale);
            i = pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        try {
            pstmt.close();
            conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return i;
    }

    public List<SaleItem> queryFromTo(String start, String end) {
        List<SaleItem> list = new ArrayList<SaleItem>();
        String sql = "select s.*,p.pid,p.pname,p.pic,sale.stime from saleitem s join sale on s.saleId=sale.sid " +
                "join product p on s.pid=p.pid " +
                "where sale.stime> ? and sale.stime <? " +
                "order by s.sid";
        Connection conn = DBUtil.getConnection();
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, start);
            pstmt.setString(2, end);
            rs = pstmt.executeQuery();
            while (rs.next()) {
                SaleItem saleItem = new SaleItem();
                saleItem.setSid(rs.getInt("s.sid"));
                saleItem.setSaleId(rs.getString("s.saleId"));
                saleItem.setScount(rs.getInt("s.scount"));
                saleItem.setSprice(rs.getFloat("s.sprice"));
                Product product = new Product();
                product.setPid(rs.getString("p.pid"));
                product.setPname(rs.getString("p.pname"));
                product.setPic(rs.getString("p.pic"));
                saleItem.setProduct(product);
                Sale sale = new Sale();
                sale.setStime(rs.getString("sale.stime"));
                saleItem.setSale(sale);
                list.add(saleItem);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    public int add(SaleItem obj) {
        int i = 0;
        String sql = "insert into saleitem(saleId,pid,scount,sprice)values(?,?,?,?)";
        Connection conn = DBUtil.getConnection();
        PreparedStatement pstmt = null;
        try {
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, obj.getSaleId());
            pstmt.setString(2, obj.getPid());
            pstmt.setInt(3, obj.getScount());
            pstmt.setFloat(4, obj.getSprice());
            i = pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        try {
            pstmt.close();
            conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return i;
    }

    public int delete(String id) {
        return 0;
    }

    public List<SaleItem> queryAll() {
        return null;
    }

    public int queryCount() {
        return 0;
    }

    public SaleItem queryObject(String id) {
        return null;
    }

    public List<SaleItem> queryPage(int offset, int size) {
        return null;
    }

    public int update(SaleItem obj) {
        return 0;
    }
}

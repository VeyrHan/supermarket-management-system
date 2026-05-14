package syh.study.java.dao;

import java.util.List;

import syh.study.java.dao.pojo.Sale;

public interface SaleDao extends BaseDao<Sale> {
	List<Sale> queryFromTo(String start,String end);
	int deleteToUser(String user);
	int deleteToVip(String vip);
}

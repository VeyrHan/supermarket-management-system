package syh.study.java.dao;

import java.util.List;

import syh.study.java.dao.pojo.SaleItem;

public interface SaleItemDao extends BaseDao<SaleItem> {
	List<SaleItem> queryFromTo(String start,String end);
	int deleteToSale(String sale);
	int deleteToProduct(String product);
}

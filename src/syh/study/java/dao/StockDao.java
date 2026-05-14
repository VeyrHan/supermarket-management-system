package syh.study.java.dao;

import java.util.List;

import syh.study.java.dao.pojo.Stock;

public interface StockDao extends BaseDao<Stock> {
	List<Stock> queryFromTo(String start,String end);
	int deleteToProduct(String product);
	int deleteToProvider(int provider);
}

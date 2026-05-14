package syh.study.java.dao;

import java.util.List;

import syh.study.java.dao.pojo.Category;

public interface CategoryDao extends BaseDao<Category> {
	int countByName(String cname);
	List<Category> queryByName(String cname);
}

package syh.study.java.dao;

import java.util.List;

import syh.study.java.dao.pojo.Unit;

public interface UnitDao extends BaseDao<Unit> {
	int countByName(String uname);
	List<Unit> queryByName(String uname);
}

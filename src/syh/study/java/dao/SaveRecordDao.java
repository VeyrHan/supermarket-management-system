package syh.study.java.dao;

import java.util.List;

import syh.study.java.dao.pojo.SaveRecord;

public interface SaveRecordDao extends BaseDao<SaveRecord> {
	List<SaveRecord> queryFromTo(String start,String end);
	int deleteToVip(String vip);
	int deleteToUser(String user);
}

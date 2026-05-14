package syh.study.java.dao;

import syh.study.java.dao.pojo.User;

public interface UserDao extends BaseDao<User> {
	User login(String uid,String upassword);
	int countById(String uid);
}

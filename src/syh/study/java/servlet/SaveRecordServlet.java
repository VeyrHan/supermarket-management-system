package syh.study.java.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import syh.study.java.dao.factory.DaoFactory;
import syh.study.java.dao.pojo.SaveRecord;

public class SaveRecordServlet extends HttpServlet {
	public void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		SaveRecord save=new SaveRecord();
		String vid=request.getParameter("vid");
		save.setVid(vid);
		Float smoney=0f;
		if(request.getParameter("smoney")!=""&&request.getParameter("smoney")!=null){
			smoney=Float.parseFloat(request.getParameter("smoney"));
		}
		save.setSmoney(smoney);
		String uid=request.getParameter("uid");
		save.setUid(uid);
		if(DaoFactory.getVipDao().queryObject(vid).getVid()==null){
			request.setAttribute("error", "会员卡号不存在！");
			request.getRequestDispatcher("error.jsp").forward(request,response);
		}else if(smoney==0f){
			request.setAttribute("error", "充值金额为0！");
			request.getRequestDispatcher("error.jsp").forward(request,response);
		}else{
			float money=smoney+DaoFactory.getVipDao().queryObject(vid).getVbalance();
			DaoFactory.getVipDao().updateVbalance(vid, money);
			DaoFactory.getSaveRecordDao().add(save);
			request.getRequestDispatcher("VipServlet?action=list").forward(request,response);
		}
	}

	public void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		doGet(request, response);
	}
}

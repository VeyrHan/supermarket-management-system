package syh.study.java.util;

import java.util.Random;

public class IDUtil {
	public static String getId() {
		StringBuffer sb = new StringBuffer();
		
		Random r = new Random();
		for(int i=0;i<=3;i++) {
			int x = r.nextInt(10);
			sb.append(x);
		}
		return sb.toString();
	}
	
	public static void main(String[] args) {
		
       StringBuffer sb = new StringBuffer();
		
		Random r = new Random();
		for(int i=0;i<=3;i++) {
			int x = r.nextInt(10);
			sb.append(x);
		}
		System.out.println(sb.toString());
	}
}

package com.student.app;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.student.model.Member;

public class MainApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
			ApplicationContext ctx= new ClassPathXmlApplicationContext("applicationContext.xml");
			Member m1 = (Member) ctx.getBean("member1");
			Member m2 = (Member) ctx.getBean("member2");
			m1.print();
			m2.print();
	}

}

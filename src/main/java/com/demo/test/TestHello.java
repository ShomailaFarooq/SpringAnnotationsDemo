package com.demo.test;

import org.springframework.beans.factory.xml.XmlBeanFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.core.io.ClassPathResource;

import com.demo.beans.Address;
import com.demo.beans.HelloWorld;
import com.demo.beans.User;

public class TestHello {

	public static void main(String[] args) {
		
		ApplicationContext ctx=new ClassPathXmlApplicationContext("springcfg.xml");
	
		
		/* Address a1=(Address)ctx.getBean("address1");System.out.println(a1); */
		User u1=(User)ctx.getBean("user"); System.out.println(u1); 
		//User u2=(User)ctx.getBean("user2"); System.out.println(u2);
		((ClassPathXmlApplicationContext)ctx).close();

	}

}

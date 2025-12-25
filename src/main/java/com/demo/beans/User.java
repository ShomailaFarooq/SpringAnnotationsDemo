package com.demo.beans;

import java.util.List;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;

import org.springframework.beans.BeansException;
import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.BeanFactoryAware;
import org.springframework.beans.factory.BeanNameAware;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.stereotype.Component;

@Component          //or@Component("user")
public class User implements  BeanNameAware, BeanFactoryAware,ApplicationContextAware, InitializingBean,DisposableBean{
	@Value("12")
	private int uid;
	@Value("Revati")
	private String uname;
	@Value("1234")
	private String mobile;
	@Autowired
	private Address address1;
	List<String> hobbies;
	private float amt;
	
	//default constructor
	public User() {
		super();
		System.out.println("in user default constructor");
	}
	
    //parameterized constructor
	public User(int uid, String uname, String mobile, Address address1) {
		super();
		this.uid = uid;
		this.uname = uname;
		this.mobile = mobile;
		this.address1 = address1;
		
	}
	
    public float getAmt() {
		return amt;
	}

	public void setAmt(float amt) {
		this.amt = amt;
	}

	//setters and getters
	public int getUid() {
		return uid;
	}

	public void setUid(int uid) {
		this.uid = uid;
		System.out.println("in user setUid");
	}

	public String getUname() {
		return uname;
	}

	public void setUname(String uname) {
		this.uname = uname;
		System.out.println("in user setUname");
	}

	public String getMobile() {
		return mobile;
	}

	public void setMobile(String mobile) {
		this.mobile = mobile;
		System.out.println("in user setMobile");
	}
	

	public Address getAddress1() {
		return address1;
	}

	public void setAddress1(Address address1) {
		this.address1 = address1;
	}


	public void setBeanName(String name) {
		System.out.println("in setBeanName "+ name);
		
	}

	public void setBeanFactory(BeanFactory beanFactory) throws BeansException {
		System.out.println("in setBeanFactory "+ beanFactory);
		
	}

	public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
		System.out.println("in setApplicationContext "+ applicationContext);
		
	}

	public void afterPropertiesSet() throws Exception {
		System.out.println("in afterPropertiesSet");
		
	}
	
	@PostConstruct
	public void myinit() {
		this.amt=10000;
	}

	@Override
	public String toString() {
		return "User [uid=" + uid + ", uname=" + uname + ", mobile=" + mobile + ", address1=" + address1
			 + ", amt=" + amt + "]";
	}

	public void destroy() throws Exception {
		System.out.println("in disposable bean destroy method");
		
	}
	
	@PreDestroy
	public void mydestroy() {
		System.out.println("in mydestroy method");
	}

	



}

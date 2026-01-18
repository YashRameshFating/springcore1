package com.springcore.lifecycle;


import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;

public class Pepsi implements InitializingBean,DisposableBean {
  private double pepsi;

  public double getPepsi() {
	return pepsi;
  }

  public void setPepsi(double pepsi) {
	this.pepsi = pepsi;
  }

  public Pepsi() {
	super();
	// TODO Auto-generated constructor stub
  }

  @Override
  public String toString() {
	return "Pepsi [pepsi=" + pepsi + "]";
  }


  @Override
  public void afterPropertiesSet() throws Exception {
	// TODO Auto-generated method stub
	  //init method
	  System.out.println("init method of pepsi class");
	
  }

  @Override
  public void destroy() throws Exception {
	// TODO Auto-generated method stub
	//destroy method
	  System.out.println("destroy method of pepsi class");
		
	  
  }
  
  
}

package com.kodewala.interfacetype2.pratice;

public class PublicNotice {
   private String notice;
   
   public PublicNotice(String notice) {
	   this.notice = notice;
   }
   public void displayNotice() {
	   System.out.println("public Notice:"+notice);
   }
}

package com.student.model;

public class Member {

		 private String memberId;
		 private String name;
		 private String phone;
		 private Card card;
		 // setters
		 public Card getCard() {
			return card;
		}
		 public String getMemberId() {
			return memberId;
		}
		 public String getName() {
			return name;
		}
		 public String getPhone() {
			return phone;
		}
		 public void setCard(Card card) {
			this.card = card;
		}
		 public void setMemberId(String memberId) {
			this.memberId = memberId;
		}
		 public void setName(String name) {
			this.name = name;
		}
		 public void setPhone(String phone) {
			this.phone = phone;
		}
		 public void print() {
		 System.out.println(memberId+" | "+name+" | "+phone+" | "+card);
		 }
		

}

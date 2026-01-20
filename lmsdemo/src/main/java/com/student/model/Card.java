package com.student.model;

public class Card {
	
		 private String cardNo;
		 private String issueDate;
		 private String validTill;
		 public String getCardNo() {
			return cardNo;
		}
		 public String getIssueDate() {
			return issueDate;
		}
		 public String getValidTill() {
			return validTill;
		}
		 public void setCardNo(String cardNo) {
			this.cardNo = cardNo;
		}
		 public void setIssueDate(String issueDate) {
			this.issueDate = issueDate;
		}
		 public void setValidTill(String validTill) {
			this.validTill = validTill;
		}
		 @Override
		public String toString() {
			 return "Card{CardNo:"+cardNo+",Issue Date:"+issueDate+",ValidTill:"+validTill+"}";
		}
}

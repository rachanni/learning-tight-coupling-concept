package com.kutikuti.learningtightcouplingconcept.service;

public class OrderService {

	private EmailService emailService;
	
	public OrderService() {
		
//		TIGHT COUPLING - creates real EmailService
		this.emailService= new EmailService();
	}
	
	public boolean processOrder(String customerEmail, String product, int quantity) {
		
//		business logic
		double totalAmount = quantity * 25.0;
		
//		This will try to send real mail during testing
		emailService.sendEmail(customerEmail,
				"Order confirmation - "+product,
				"Thank you for ordering "+quantity+ " " + product + ". Total Amount: $"+
				totalAmount
				);
		return true;
	}
	
	public boolean cancelOrder(String customerEmail, String orderId) {
		
//		This will also try to send real mail
		emailService.sendEmail(
				customerEmail,
				"Order Cancelled - " + orderId,
				"Your order " + orderId + "has been cancelled successfully."
				);
		return true;
	}
}

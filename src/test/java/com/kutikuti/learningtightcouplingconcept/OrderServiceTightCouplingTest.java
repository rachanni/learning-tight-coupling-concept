package com.kutikuti.learningtightcouplingconcept;

import static org.junit.Assert.assertTrue;

import org.junit.jupiter.api.Test;

import com.kutikuti.learningtightcouplingconcept.service.OrderService;

public class OrderServiceTightCouplingTest {

	
	@Test
	public void testProcessOrder_TriesToSendRealEmails() {
		
//		Arrange
		OrderService orderService = new OrderService();
		
		
//		Act & Assert - This test "passes" but causes real side effects!
		boolean result = orderService.processOrder("realperson@gmail.com", "iphone", 2);
		
		assertTrue(result);
//		CHECK CONSOLE - You will see:
//		SENDING MAIL to: realperson@gmail.com
//		Subject: Order confirmation - iphone
//		Body: Thank you for ordering 2 iphone. Total Amount: $50.0
//		--------------Email sent successfully----------------
	}
	
	@Test
	public void testCancelOrder_TriesToSendRealEmails() {
		
//		Arrange
		OrderService orderService = new OrderService();
		
//		Act & Assert
		boolean result = orderService.cancelOrder("customer@company.com", "ORD12345");
		
		
		assertTrue(result);
//		CHECK CONSOLE - You will see:
//		SENDING REAL MAIL to: customer@company.com
//		Subject: Order Cancelled - ORD12345
//		Body: Your order ORD12345 has been cancelled successfully.
//		----------------Email sent successfully--------------
		
	
	}
}

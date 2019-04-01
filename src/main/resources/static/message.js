/**
 * 
 */
$("#save_message").click(function() 
		{
	
			var user = getCookie("userId");
			var userType = getCookie("userType");
			//var url ;
		
			var sendingUserId=user;
	
			var orderNo = $('input[name=order_No]').val();
			var subjectName = $('input[name=subject_name]').val();
			var vendorId = $('input[name=vendor_id]').val();
			var messageDescription = $('textarea[name=message_description]').val();
			var sendingUserId="agent1";
						
			var message = {
				"sendingUserId" : sendingUserId,
				"orderNo" : orderNo,
				"subject" : subjectName,
				"messageBody" : messageDescription,
				"vendorId": vendorId
			};
			
			console.log("message  >>"+ message) 
			
			$.ajax({
						type : "POST",
						url : "/message/" + sendingUserId,
						contentType : "application/json",
						data : JSON.stringify(message),
						success : function(result) {
							
							//showAlert("Message Created!");
							location.href= "/messageBoard.html";
							},
						dataType : 'json'
					});
		});




$(document).ready(function() {
	
	$("#includedContent").load("LHSMenu.html"); 


});


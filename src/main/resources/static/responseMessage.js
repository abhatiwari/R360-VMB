/**
 * 
 */


$(document).ready(function() {
	
	$("#includedContent").load("LHSMenu.html"); 

	var threadId = getCookie("threadId");

	var user = getCookie("userId");
	var userType = getCookie("userType");
	var direction ;
	
	if(userType == "vendor") {
		 $("#vendorthreadStatus").show();
		 $("#agentThreadStatus").hide();
	}
	else {
		 $("#agentThreadStatus").show();
		 $("#vendorthreadStatus").hide();
	}
	
	$.ajax({
				type : "GET",
				url : "/findMessages/" + threadId,
				contentType : "application/json",
				//data : JSON.stringify(data),
				success : function(result) {
					//console.log("result : " + JSON.stringify(result));
						
					var lastestMsg  = result[0];
					
					$("#orderNo").val(lastestMsg.orderNo);
					$("#subjectName").val(lastestMsg.subject);
					//$("#sendingUserId").val(lastestMsg.sendingUserId);
					if(userType == "vendor"){
						$("#sendingUserId").val(lastestMsg.sendingUserId);
					}else {
						$("#sendingUserId").val(user);
					}
					
					
					$("#vendorId").val(lastestMsg.vendorId);
					$("#msgId").val(lastestMsg.messageId);
					$("#threadId").val(threadId);
					//$('#created-by').html("Created By : " + lastestMsg.sendingUserId + " @ " + lastestMsg.sentTimestamp) ;

					
					console.log("result after splice :" + result.length);
					
						$.each(result, function(index, message){
							console.log("thread : " + message);
							displayMessages(index, message);
						});
					
					},
				error: function(err){
					console.log("Err : " + err);
				},
				dataType : 'json'
			});
});


function remainingCharacters(value) {
		  var maxLength = 500;
		 //// $(this).val();
		  console.log(">>> " + value);
		  var length = value.length;
		 var remaining = maxLength-length;
		 $('#chars').text(remaining);
	
}

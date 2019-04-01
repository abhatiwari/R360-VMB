/**
 * 
 */

function getCookie(cname) {
	    var name = cname + "=";
	   // console.log(document.cookie);
	    var decodedCookie = decodeURIComponent(document.cookie);
	    var ca = decodedCookie.split(';');
	    for(var i = 0; i <ca.length; i++) {
	        var c = ca[i];
	        while (c.charAt(0) == ' ') {
	            c = c.substring(1);
	        }
	        if (c.indexOf(name) == 0) {
	            return c.substring(name.length, c.length);
	        }
	    }
	    return "";
	}

function setDateFormat(date){
	
	var dateTime = date.split("T");
	var d = new Date(dateTime[0]);
	var datePart = d.getDate() + "-" + (d.getMonth()+1) + "-" + d.getFullYear() ;
	var timePart = dateTime[1].split(".")[0];
	
	return datePart + " "+  timePart;
}

function displayMessages(index, message) {
	
	var user = getCookie("userId");
	var userType = getCookie("userType");
	var sender ;

	var sendingUserId=user;
	
	if(message.direction == "VENDOR_TO_BANK") {
		sender = message.vendorId;
	}
	else {
		sender = message.sendingUserId;
	}

	var content = '<div class="row"><label class="col-1" style="text-align: right; margin-left:-40px">'+ ' #' + (index+1) +'</label><div  class="col-11"><textarea rows="2" class="form-control"  placeholder="" name="subject" id="subject" value="'+ message.messageBody + '" readonly="readonly">'+ message.messageBody + '</textarea><label class="control-label" style="font-size:small;">'+ sender + '@ ' + setDateFormat(message.sentTimestamp) + '</label></div></div>';
	$("#messages").append(content);
}


/*$("#save_message").click(function() 
		{
	
			var user = getCookie("userId");
			var userType = getCookie("userType");
			//var url ;
		
			var sendingUserId=user;
			
			if(userType == "vendor") {
				var sendingUserId=;
				url = "/threads/"+user;
			}
			else {
				url = "/agentthreads/" + user;
			}
	
	
			var orderNo = $('input[name=order_No]').val();
			var subjectName = $('input[name=subject_name]').val();
			var vendorId = $('input[name=vendor_id]').val();
			var messageDescription = $('textarea[name=message_description]').val();
			//var sendingUserId=sendingUserId;
						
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
*/



$("#response_message").click(function() {
	
	var user = getCookie("userId");
	var userType = getCookie("userType");
	var direction ;
	var threadStatus;

	var sendingUserId=user;
	
	if(userType == "vendor") {
		 direction = "VENDOR_TO_BANK";
		 threadStatus = $("#vendorthreadStatus :selected").text();
	}
	else {
		direction = "BANK_TO_VENDOR";
		threadStatus = $("#agentThreadStatus :selected").text();
	}
	
	var orderNo = $('input[name=order_No]').val();
	var subjectName = $('input[name=subject_name]').val();
	var messageDescription = $('textarea[name=message_description]').val();
	var threadId = $('input[name=threadId]').val();
	var sendingUserId = $('input[name=sendingUserId]').val();
	var vendorId = $('input[name=vendorId]').val();	

	var data = {
		"vendorId" : vendorId,
		"orderNo" : orderNo,
		"subject" : subjectName,
		"messageBody" : messageDescription,
		"sendingUserId": sendingUserId,
		"direction": direction,
		"threadId":threadId
		//"threadStatus":threadStatus
	};
	
	console.log("datat : "  + JSON.stringify(data));
	
	$.ajax({
				type : "POST",
				url : "/responseMessage/" + threadId + "/"+ threadStatus,
				contentType : "application/json",
				data : JSON.stringify(data),
				success : function(result) {
					console.log("result : " + JSON.stringify(result));
					location.href= "/messageBoard.html";
					},
				dataType : 'json'
			});
});


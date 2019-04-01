

var getUrlParameter = function getUrlParameter(sParam) {
    var sPageURL = window.location.search.substring(1),
        sURLVariables = sPageURL.split('&'),
        sParameterName,
        i;

    for (i = 0; i < sURLVariables.length; i++) {
        sParameterName = sURLVariables[i].split('=');

        if (sParameterName[0] === sParam) {
            return sParameterName[1] === undefined ? true : decodeURIComponent(sParameterName[1]);
        }
    }
};


function respondMessage() {
	var threadId = $(this).data("threadId");
	var thrId = getUrlParameter('thId');
	document.cookie="threadId="+ thrId;
	location.href="responseMessage.html";
}

$(document).ready(function() {
	
	$("#includedContent").load("LHSMenu.html"); 
	
	var threadId = getUrlParameter('thId');

	var user = getCookie("userId");
	var userType = getCookie("userType");
	//var url ;

	if(userType == "vendor") {
		//url = "/threads/"+user;
	}
	else {
		//url = "/agentthreads/" + user;
	}
	
	
	
	$.ajax({
				type : "GET",
				url : "findMessages/" + threadId ,
				contentType : "application/json",
				success : function(result) {
					//console.log("result : " + JSON.stringify(result));
					
					var lastestMsg  = result[0];
					var sender;
					
					if(lastestMsg.direction == "VENDOR_TO_BANK") {
						sender = lastestMsg.vendorId;
					}
					else {
						sender = lastestMsg.sendingUserId;
					}

					
					
					$("#msgId").val(lastestMsg.messageId);
					$("#orderNo").val(lastestMsg.orderNo);
					$("#subject").val(lastestMsg.subject);
					$("#message").val(lastestMsg.messageBody);
					$('#respond').data('threadId', lastestMsg.threadId); //setter
					$('#created-by').html("Created By : " + sender + ", Time : " + setDateFormat(lastestMsg.sentTimestamp)) ;
					if(lastestMsg.readStatus=="VIEWED"){
						console.log("viewed ");
						$("#mark-read").prop('checked', true);
						$("#mark-read").prop('disabled', true);
					}
					
					// Removing 1st message
					result.splice(0,1);
					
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


function markAsRead(){
	
	var msgId = $("#msgId").val();
	
	$.ajax({
		type : "PUT",
		url : "message/mark-read/"+ msgId,
		contentType : "application/json",
		success : function(result) {
			console.log("Marked as read : " + JSON.stringify(result));	
			console.log("mark as read ");
			$("#displayMsg").html("<i class='fas fa-check' style='font-size:10px; color:green; margin-left:3px'> Marked message as read </i>");
			$("#mark-read").prop('disabled', true);
			},
		error: function(err){
			console.log("Err : " + err);
		},
		dataType : 'json'
	});	
	
}

function setDateFormat(date){
	
	var dateTime = date.split("T");
	var d = new Date(dateTime[0]);
	var datePart = d.getDate() + "-" + (d.getMonth()+1) + "-" + d.getFullYear() ;
	var timePart = dateTime[1].split(".")[0];
	
	return datePart + " " + timePart;
}

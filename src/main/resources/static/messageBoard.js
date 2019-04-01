/**
 * 
 */



$(document).ready(function() {
	
	$("#includedContent").load("LHSMenu.html"); 
	var user = getCookie("userId");
	var userType = getCookie("userType");
	
	//  Generate tooltips for longer messages.  
	 $('[data-toggle="tooltip"]').tooltip({ placement:"bottom" }); 
	
	var url ;
	
	console.log("user : " + user);

	if(userType == "vendor") {
		url = "/threads/"+user;
	}
	else {
		url = "/agentthreads/" + user;
	}
	
	
	$.ajax({
				type : "GET",
				url : url ,
				contentType : "application/json",
				//data : JSON.stringify(data),
				success : function(result) {
					//console.log("result : " + JSON.stringify(result));
					
					$.each(result, function (key, val) {

						$.each(val, function(index, thread){
							console.log("thread : " + thread);
							setMessageThread(key, index, thread);
						});
						
					});
					
					},
				error: function(err){
					console.log("Err : " + err);
				},
				dataType : 'json'
			});
});

function setMessageThread(key, index ,val){
	
	var dblChk = "";
	if(val.readStatus == "VIEWED"){
		console.log("viewed");
		//dblChk = "<i class='fa fa-double-check'></i>";
		dblChk = "<i class='fas fa-check-double' style='font-size:9px; color:blue; margin-right:3px'></i>";
	}
	
	var body ;
	if(val.messageBody.length > 40) {
		body = val.messageBody.substring(0, 40);
		body = body + "<a href='#' data-toggle='tooltip' title='" + val.messageBody +  "'> ...more</a>"+ "";
		//body = body + "<a href='#' data-toggle='tooltip' title='Message :'  data-content="+ val.messageBody +">..more</a>";
	}
	else {
		//console.log("not longer than 40");
		body = val.messageBody;
	}

	$("<tr id='thread" + (val.id + 1 ) + "'>").html(
			"<td>" + (index + 1) + "</td>" +
		 	"<td>"+ dblChk +"<a href='/viewMessage.html?thId=" + val.threadId + "'>"+val.subject + "</a></td>" +
	        "<td>" + body + "</td>" +
	        "<td>" + setDateFormat(val.sentTimestamp) + "</td>" +
	        "<td>" + val.orderNo + "</td>").appendTo('#' + key.toLowerCase() + ' > tbody');
	
	
}

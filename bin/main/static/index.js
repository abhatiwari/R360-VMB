/**
 * 
 */
	function msgHide() {
		$("#register-info").hide();	
		$("#login-info").hide();
	}
	function removeMsgClass() {
		 $("#register-info").removeClass();
		 $("#login-info").removeClass();
	}
	

$( document ).ready(function() {
	
	msgHide();
	
	$("#register-info").hide();
	$("#login-info").hide();

	
	$("#register-submit").click( function() {
		console.log('register clicked');
		var phone = $('#register-phone').val();
		var password = $('#register-password').val();
		var cnfPassword = $('#confirm-password').val();
		
		if(phone.length === 0 || password.length <= 0){
			$("#register-info > p").html("Please enter mobile number and password.");
			  $("#register-info").removeClass();
			  $("#register-info").addClass("alert alert-warning")
			 $("#register-info").show();
			  return;
		}
		
		
		if(password != cnfPassword) {
			$("#register-info > p").html("Password doesn't match"); 
			$("#register-info").removeClass();
			$("#register-info").addClass( "alert alert-warning" );
			$("#register-info").show();
			return;
		}
		else {
			$("#register-info").removeClass();
		}

		var data = {"phone": phone  , "password": password };
		 $.ajax({
		  type: "POST",
		  url: "/register-user",
		  contentType : "application/json",
		  data: JSON.stringify(data),
		  success: function(data) { 
	 		  jsonOld = JSON.parse(data);
			  console.log(jsonOld);
			  var msg = jsonOld.message
			  $("#register-info > p").html(msg);
			 
			  $("#register-info").removeClass();
			  if(msg.indexOf("Success") != -1){
				  	console.log("if");
				  	$("#register-info").addClass("alert alert-success")
			  }
			  else{
				  	console.log("else");
				  $("#register-info").addClass("alert alert-warning")
			  }
			  
			  $("#register-info").show();
			 },
		  dataType: 'text'
		}); 
	});

	
$("#login-submit").click( function() {
	console.log('login clicked');
	
	var phone = $("#login-phone").val();
	var password = $("#login-password").val();
	
	if(phone.length === 0 || password.length <= 0){
		$("#login-info > p").html("Please enter mobile number and password.");
		  $("#login-info").removeClass();
		  $("#login-info").addClass("alert alert-warning")
		 $("#login-info").show();
		  return;
	}

	var data = {"phone": phone  , "password": password };
	 $.ajax({
	  type: "POST",
	  url: "/login",
	  contentType : "application/json",
	  data: JSON.stringify(data),
	  success: function(data) { 
 		  jsonOld = JSON.parse(data);
 		 var msg = jsonOld.message;
		  //console.log(jsonOld);
		  $("#login-info > p").html(msg);
		  $("#login-info").removeClass();
		  if(msg.indexOf("Success") != -1){
			  	console.log("if");
			  	$("#login-info").addClass("alert alert-success");
			  	console.log("UserID cookie : " + phone);
			  	 document.cookie = "userId="+ phone;
					 setTimeout(window.location.href="/project.html", 4000);

		  }
		  else{
			  	console.log("else");
			  $("#login-info").addClass("alert alert-warning")
		  }
		  $("#login-info").show(); 
		 },
	  dataType: 'text'
	 }); 
	});

});


$(function() {

    $('#login-form-link').click(function(e) {
    	console.log('link');
    	removeMsgClass();
    	msgHide();
		$("#login-form").delay(100).fadeIn(100);
 		$("#register-form").fadeOut(100);
		$('#register-form-link').removeClass('active');
		$(this).addClass('active');
		e.preventDefault();
	});
	$('#register-form-link').click(function(e) {
		removeMsgClass();
		msgHide();
		
		console.log('link');
		$("#register-form").delay(100).fadeIn(100);
 		$("#login-form").fadeOut(100);
		$('#login-form-link').removeClass('active');
		$(this).addClass('active');
		e.preventDefault();
	});

	
});

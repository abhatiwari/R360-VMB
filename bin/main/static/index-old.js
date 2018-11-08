/**
 * 
 */
$( document ).ready(function() {
$("#register").click( function() {
	var phone = $('input[name=phone]').val();
	var password = $('input[name=password]').val();

	var data = {"phone": phone  , "password": password };
	 $.ajax({
	  type: "POST",
	  url: "/register-user",
	  contentType : "application/json",
	  data: JSON.stringify(data),
	  success: function(data) { 
 		  jsonOld = JSON.parse(data);
		  console.log(jsonOld);
		  $("#info").html(jsonOld.message);  
		 },
	  dataType: 'text'
	}); 
});

	
	/*$("#register-form").click( function() {
		console.log('register clicked');
		var phone = $('#register-phone]').val();
		var password = $('#register-password]').val();

		var data = {"phone": phone  , "password": password };
		 $.ajax({
		  type: "POST",
		  url: "/register-user",
		  contentType : "application/json",
		  data: JSON.stringify(data),
		  success: function(data) { 
	 		  jsonOld = JSON.parse(data);
			  console.log(jsonOld);
			  $("#info").html(jsonOld.message);  
			 },
		  dataType: 'text'
		}); 
	});*/
	
	
	$("#login").click( function() {
		var phone = $('input[name=phone]').val();
		var password = $('input[name=password]').val();

		var data = {"phone": phone  , "password": password };
		 $.ajax({
		  type: "POST",
		  url: "/login",
		  contentType : "application/json",
		  data: JSON.stringify(data),
		  success: function(data) { 
	 		  jsonOld = JSON.parse(data);
			  console.log(jsonOld);
			  $("#info").html(jsonOld.message);  
			 },
		  dataType: 'text'
		}); 
	});

	
	
/*$("#login-form").click( function() {
	console.log('login clicked');

	var phone = $('#login-phone]').val();
	var password = $('#login-password]').val();

	var data = {"phone": phone  , "password": password };
	 $.ajax({
	  type: "POST",
	  url: "/login",
	  contentType : "application/json",
	  data: JSON.stringify(data),
	  success: function(data) { 
 		  jsonOld = JSON.parse(data);
		  console.log(jsonOld);
		  $("#info").html(jsonOld.message);
		  
		 },
	  dataType: 'text'
	}); 
});*/
});
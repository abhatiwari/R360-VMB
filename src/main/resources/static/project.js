/**


 * 
 */

function getCookie(cname) {
	    var name = cname + "=";
	    console.log(document.cookie);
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

$( document ).ready(function() {
	 var userId = getCookie("userId");
	 var projectId = getCookie("projectId");

	 $('input[name=projectId]').val(projectId);
	 $('input[name=userId]').val(userId);

	 
	 console.log("userId" + userId);
	 $.ajax({
		  type: "GET",
		  url: "/users/"+userId+"/projects",
		  contentType : "application/json",
		  //data: JSON.stringify(data),
		  success: function(data) {
			  console.log(data);
			  $('#project_drop').empty()
				$('#project_drop').append('<option value=""> Select Project </option>');
				for (var i=0;  i<data.length ; i++){
					$('#project_drop').append('<option value='+ data[i].id+'  id='+ data[i].id+'>'+ data[i].name +'</option>');
				}
			 },
		  dataType: 'json'
		});	
	 
$("#createProject").click( function() {
	
	var projectName = $('input[name=project_name]').val();
	var projectDiscription = $('textarea[name=project_description]').val();
	 var userId = getCookie("userId");
	console.log('userId' + userId);
	var data = {"name": projectName  , "description": projectDiscription };
	 $.ajax({
	  type: "POST",
	  url: "/users/"+userId+"/projects",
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

$("#project_drop").change( function() {
	
	var projectId = $('#project_drop').val();
	console.log('projectId' + projectId);
	
	 document.cookie = "projectId="+ projectId;	
	 setTimeout(window.location.href="/endpoint.html", 4000);
});
});
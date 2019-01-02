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

function viewProject(projectId, projectName ,deployed) {
//console.log('projectId : ' + projectId); 
 document.cookie = "projectId="+ projectId;	
 document.cookie = "projectName="+ projectName;	
 document.cookie = "deployed="+deployed;
 setTimeout(window.location.href="/endpoint.html", 4000);

 /*if(!deployed){
	 $("#deployProject").prop("disabled", true);
 }*/

}

function viewEndpointDetails(endpointId){
	document.cookie = "endpointId="+ endpointId;
	location.href="responses.html";
}


function setEndpointInTable(endpoint) {
	var deployed = getCookie("deployed");
	var disabled = "";
	 if(deployed==null){
		 //$("#deployProject").prop("disabled", false);
		 disabled = "disabled";
	}
	 $('<tr>').html(
		        "<td>" + endpoint.endPointName + "</td>" +
		        "<td>" + endpoint.url + "</td>" +
		        "<td>" + endpoint.headers + "</td>" +
		        "<td><p data-placement='top' data-toggle='tooltip' title='View'><button class='btn btn-primary btn-xs' data-id='"+endpoint.id+"' data-toggle='modal' data-target='#view' onclick='viewEndpointDetails("+endpoint.id+")'><span class='glyphicon glyphicon-eye-open'></span></button></p></td>" +
		        //"<td><p data-placement='top' data-toggle='tooltip' title='Edit'><button class='open-Edit btn btn-primary btn-xs' data-id='"+endpoint.id+"' data-toggle='modal' data-target='#modalEdit' data-ename='"+endpoint.endPointName+"' data-url='"+endpoint.url+"' data-headers='"+ endpoint.headers +"' data-json='"+endpoint.jsonBody+"'><span class='glyphicon glyphicon-edit'></span></button></p></td>" +
		        "<td>"+ generateURL(endpoint.url) + "</td>" +
		        "<td><p data-placement='top' data-toggle='tooltip' title='Run'><button class='run-Enpoint btn btn-primary btn-xs' "+ disabled +" data-id='"+endpoint.id+"' data-toggle='modal' data-target='#runModal' data-ename='"+endpoint.endPointName+"' data-url='"+endpoint.url+"' data-headers='"+ endpoint.headers +"' data-json='"+endpoint.jsonBody+"' name='run_endpoint' ><span class='glyphicon glyphicon-play'></span></button></p></td>" +
		        "<td><p data-placement='top' data-toggle='tooltip' title='Delete'><button class='delete-Enpoint btn btn-primary btn-xs' data-id='"+endpoint.id+"' data-name='"+endpoint.endPointName+"' data-url='"+endpoint.url+"' data-toggle='modal' data-target='#deleteModal' data-id='"+endpoint.id+"'><span class='glyphicon glyphicon-trash'></span></button></p></td>").appendTo('#endpointsTable > tbody');
}


function setProjectsList(){
	
	var userId = getCookie("userId");
	var projectId = getCookie("projectId");
	
	 $('input[name=projectId]').val(projectId);
	 $('input[name=userId]').val(userId);

	 console.log("userId" + userId);
	 $.ajax({
		  type: "GET",
		  url: "/users/"+userId+"/projects",
		  contentType : "application/json",
		  success: function(data) {
			  console.log(data.length);
				for (var i=0;  i<data.length ; i++){
					console.log("setProjectsList ::: data :: " + data[i].name);
					//$('#project_drop').append('<option value='+ data[i].id+'  id='+ data[i].id+'>'+ data[i].name +'</option>');
					$("#projects").append('<li id="project'+data[i].id+'"><a href="#" onclick="viewProject('+ data[i].id +', \''+ data[i].name +'\','+ data[i].deployed +')">'+ data[i].name +'</a></li>');
				}
			 },
		  dataType: 'json'
		});	
	 
	// var projectId = getCookie("projectId");
		$("#project"+projectId).addClass("active");
		console.log("added active class to project"+projectId);
}

function setEndpointsList(){
	var projectId = getCookie("projectId");
	 var userId = getCookie("userId");
	 var deployed = getCookie("deployed");

	 console.log("projectId" + projectId);
	  $.ajax({
	  type: "GET",
	  url: "/project/"+projectId+"/endpoint",
	  contentType : "application/json",
	  success: function(data) {
		  $.each(data, function(i, endpoint) {
			  console.log("setEndpointsList ::: endpoint >>> " + endpoint);
			  $("#endpoints").append('<li id="endpoint'+endpoint.id+'"><a href="#" onclick="viewEndpointDetails('+endpoint.id+')">'+ endpoint.endPointName +'</a></li>');
			  
			 var endpointTable =  $("#endpointsTable > tbody");
			 
			 if(endpointTable){
				 setEndpointInTable(endpoint);
			 }
			 else{
				 console.log("Not Endpoint html!! ");
			 }
			  
			 
			 $("#project"+projectId).addClass("active");
			// var endpointId = getCookie("endpointId");
			//	$("#endpoint"+endpointId).addClass("active");
				//console.log("added active class to endpoint"+endpointId);
				
			  
			   /* $('<tr>').html(
			        "<td>" + endpoint.endPointName + "</td>" +
			        "<td>" + endpoint.url + "</td>" +
			        "<td>" + endpoint.headers + "</td>" +
			        "<td><p data-placement='top' data-toggle='tooltip' title='View'><button class='btn btn-primary btn-xs' data-id='"+endpoint.id+"' data-toggle='modal' data-target='#view' onclick='viewEndpointDetails("+endpoint.id+")'><span class='glyphicon glyphicon-eye-open'></span></button></p></td>" +
			        "<td><p data-placement='top' data-toggle='tooltip' title='Edit'><button class='open-Edit btn btn-primary btn-xs' data-id='"+endpoint.id+"' data-toggle='modal' data-target='#modalEdit' data-ename='"+endpoint.endPointName+"' data-url='"+endpoint.url+"' data-headers='"+ endpoint.headers +"' data-json='"+endpoint.jsonBody+"'><span class='glyphicon glyphicon-edit'></span></button></p></td>" +
			        "<td><p data-placement='top' data-toggle='tooltip' title='Run'><button class='run-Enpoint btn btn-primary btn-xs' data-id='"+endpoint.id+"' data-toggle='modal' data-target='#runModal' data-ename='"+endpoint.endPointName+"' data-url='"+endpoint.url+"' data-headers='"+ endpoint.headers +"' data-json='"+endpoint.jsonBody+"' name='run_endpoint' ><span class='glyphicon glyphicon-play'></span></button></p></td>" +
			        "<td><p data-placement='top' data-toggle='tooltip' title='Delete'><button class='delete-Enpoint btn btn-primary btn-xs' data-id='"+endpoint.id+"' data-name='"+endpoint.endPointName+"' data-url='"+endpoint.url+"' data-toggle='modal' data-target='#deleteModal' data-id='"+endpoint.id+"'><span class='glyphicon glyphicon-trash'></span></button></p></td>").appendTo('#endpointsTable > tbody');*/
		//onclick='runEndpoint("+endpoint.id+", "+endpoint.endPointName+", "+ endpoint.url+", "+ endpoint.headers+", "+endpoint.jsonBody+")'
			});
		 },
	  error: function(error) {
		  console.log("error:: "+ error);
	  },
	  dataType: 'json'
	}); 
	  
	  if(!deployed){
			 $("#deployProject").prop("disabled", false);
		}
	  
}


/***** Set Responses *****/


function setResponseList(){
	 var userId = getCookie("userId");
	 var projectId = getCookie("projectId");
	 var endpointId = getCookie("endpointId");

	 $("#endpointId").val(endpointId);
	 $("#projectId").val(projectId);
	 $("#userId").val(userId);
	 
	 
	  $.ajax({
	  type: "GET",
	  url: "endpoints/"+  endpointId +"/responses",
	  contentType : "application/json",
	  success: function(data) {
		  $.each(data, function(i, response) {
			 // console.log("response name :" + response.name);
			//  $("#responses").append('<li><a href="#" onclick="viewResponseDetails('+response.id+')">'+ response.name +'</a></li>');
			  
			  setResponseInTable(response);
			  
			 /* var checked = "";
			  if(response.active==true){
				  checked = "checked='checked'";
			  }
			  console.log("json parsed::: " + JSON.stringify(response.message));
			    $('<tr>').html(
			        "<td>" + response.name + "</td><td>" + response.message + "</td><td><input type='radio' name='radioActive' value='"+ response.id +"' "+ checked+"></td><td><p data-placement='top' data-toggle='tooltip' title='View'><button class='open-Edit btn btn-primary btn-xs' id="+response.id+" data-name='"+response.name+"' data-id='"+ response.id +"' data-message="+ JSON.stringify(response.message) +" data-active='"+response.active+"' data-toggle='modal' data-target='#edit' ><span class='glyphicon glyphicon-edit'></span></button></p></td>").appendTo('#responsesTable > tbody');*/
			});
		 },
	  error: function(error) {
		  console.log("error:: "+ error);
	  },
	  dataType: 'json'
	}); 
	
}


function setResponseInTable(response) {
	var checked = "";
	if(response.active==true){
		  checked = "checked='checked'";
	  }
	 $('<tr>').html(
		        "<td>" + response.name + "</td><td>" + response.message + "</td><td><input type='radio' name='radioActive' value='"+ response.id +"' "+ checked+"></td><td><p data-placement='top' data-toggle='tooltip' title='View'><button class='open-Edit btn btn-primary btn-xs' id="+response.id+" data-name='"+response.name+"' data-id='"+ response.id +"' data-message="+ JSON.stringify(response.message) +" data-active='"+response.active+"' data-toggle='modal' data-target='#edit' ><span class='glyphicon glyphicon-edit'></span></button></p></td>"
		         + "<td><p data-placement='top' data-toggle='tooltip' title='Delete'><button class='delete-Response btn btn-primary btn-xs' data-id="+response.id+" data-name='"+response.name+"' data-message="+ JSON.stringify(response.message) +" data-active='"+response.active+"' data-toggle='modal' data-target='#deleteModal' ><span class='glyphicon glyphicon-trash'></span></button></p></td>").appendTo('#responsesTable > tbody');
}


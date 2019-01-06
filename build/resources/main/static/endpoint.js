/**


 * 
 */

/*function getCookie(cname) {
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
	}*/


/*$(document).on("click", ".open-Edit", function () {
    var endpointId = $(this).data('id');
    var endpointName = $(this).data('ename');
    var url = $(this).data('url');
    var headers = $(this).data('headers');
    var jsonBody = $(this).data('json');
    console.log("jsonBody >>>> "+ jsonBody);
    
    $(".modal-body #modal_endpointId").val( endpointId );
    $(".modal-body #modal_endpointName").val( endpointName );
    $(".modal-body #modal_url").val( url );
    $(".modal-body #modal_headers").val( headers );
    $(".modal-body #modal_jsonBody").val( JSON.stringify(jsonBody) );

});*/

$(document).on("click", ".run-Enpoint", function () {
    var endpointId = $(this).data('id');
    var endpointName = $(this).data('ename');
    var url = $(this).data('url');
   var headers = $(this).data('headers');
    //var jsonBody = $(this).data('json');
    console.log("jsonBody >>>> "+ jsonBody);
    
    $(".modal-body #run_endpointId").val( endpointId );
    $(".modal-body #run_endpointName").val( endpointName );
    $(".modal-body #run_url").val( url );
    $(".modal-body #run_headers").val( headers );
   // $(".modal-body #run_jsonBody").val( JSON.stringify(jsonBody) );
    //$(".modal-body #run_jsonBody").val( "" );


});

$(document).on("click", ".delete-Enpoint", function () {
    var endpointId = $(this).data('id');
    var endpointName = $(this).data('name');
    var url = $(this).data('url');
    console.log("url >>>> "+ url);
    
    $(".modal-body #del_Id").val( endpointId );
    $(".modal-body #del_Name").val( endpointName );
    $(".modal-body #del_Url").val( url );
   // $(".modal-body #run_headers").val( headers );
   // $(".modal-body #run_jsonBody").val( JSON.stringify(jsonBody) );

});


$( document ).ready(function() {	
	setProjectsList();
	setEndpointsList();
	
	var projectName = getCookie('projectName');
	
	
/**** Reset Endpoint Form ****/
function resetEndpointForm(){
	$('input[name=endPoint_name]').val("");
	$('input[name=url]').val("");
}


/**********************Fetch Endpoint and show in table***************************/
$("#createProjectEndpoint").click( function() {
	var endPointName = $('input[name=endPoint_name]').val();
	
	if(/\s/g.test(endPointName))
		{
			$(".help-block").show();
			return;
		}
	
	var url = $('input[name=url]').val();
	var headers = $('input[name=headers]').val();
	var projectId = getCookie("projectId");
	
	var data = {"endPointName": endPointName  ,"url":url,"headers":headers ,"jsonBody": ""};
	 $.ajax({
	  type: "POST",
	  url: "project/"+ projectId +"/endpoint",
	  contentType : "application/json",
	  data: JSON.stringify(data),
	  success: function(endpoint) { 
		  setEndpointInTable(endpoint);
		  resetEndpointForm();
		  $("#endpoints").append('<li id="endpoint'+endpoint.id+'"><a href="#" onclick="viewEndpointDetails('+endpoint.id+')">'+ endpoint.endPointName +'</a></li>');
	  },
	  dataType: 'json'
	}); 
});


/***  Delete Endpoint Start ***/

$("#deleteEndpoint").click( function() {
	var projectId = getCookie("projectId");
	
	var endpointId = $("#del_Id").val();
	
	$.ajax({
		  type: "DELETE",
		  url: "endpoints/"+endpointId,
		  success: function(result) {
			 //var result = JSON.parse(data);
			 console.log("delete result : " + result);
			 var qqq = $(this).closest('.modal');
			   $(qqq).modal('hide');
			// $("#deleteModal").modal("hide");
		  },
		  error: function(error) {
			  console.log("error:: "+ error);
		  },
		  dataType: 'text'
		}); 
});

/*** Delete Endpoint End ***/

});



function runEndpoint() {
	
console.log("run method called");
var projectId = getCookie("projectId");
var userId = getCookie("userId");
	
	var path = $("input[name=run_url]").val();
	
	var url = generateURL(path);
	var methodType = $("textarea#run_headers").val().split("=")[1];
	console.log("methodType : " + methodType );

	 $.ajax({
	  type: methodType,
	  url: url,
	  contentType : "application/json",
	 // data: JSON.stringify(data),
	  success: function(resp) { 
		  console.log(" run response : " + JSON.stringify(resp));
		  $("#run_response").val(JSON.stringify(resp));
		  
	  },
	  error: function(error) { 
		  console.log(" error :" + error);
		  $("#run_response").attr("style", "color:red");
		  $("#run_response").val(JSON.stringify(error));
	  },
	  dataType: 'text'
	}); 
		
}


function generateURL(path){
	
	var projectId = getCookie("projectId");
	var hostIp = getCookie("hostIp");
	var hostPort = getCookie("hostPort");
	var url = "http://" + hostIp + ":" + hostPort  + "/" + projectId ;
	if(path.startsWith("/")){
		url = url + path;
	}
	else {
		url = url + "/" + path;
	}

	return url;
}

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


$(document).on("click", ".open-Edit", function () {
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

});

$(document).on("click", ".run-Enpoint", function () {
    var endpointId = $(this).data('id');
    var endpointName = $(this).data('ename');
    var url = $(this).data('url');
    var headers = $(this).data('headers');
    var jsonBody = $(this).data('json');
    console.log("jsonBody >>>> "+ jsonBody);
    
    $(".modal-body #run_endpointId").val( endpointId );
    $(".modal-body #run_endpointName").val( endpointName );
    $(".modal-body #run_url").val( url );
    $(".modal-body #run_headers").val( headers );
    $(".modal-body #run_jsonBody").val( JSON.stringify(jsonBody) );
    $(".modal-body #run_jsonBody").val( "" );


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
	//$(".card-body").html("Project : " + projectName);
	
	//endpoint


	 /*var userId = getCookie("userId");

	 console.log("projectId" + projectId);
	  $.ajax({
	  type: "GET",
	  url: "/project/"+projectId+"/endpoint",
	  contentType : "application/json",
	  success: function(data) {
		  $.each(data, function(i, endpoint) {
			  //console.log(endpoint);
			    $('<tr>').html(
			        "<td>" + endpoint.endPointName + "</td>" +
			        "<td>" + endpoint.url + "</td>" +
			        "<td>" + endpoint.headers + "</td>" +
			        "<td><p data-placement='top' data-toggle='tooltip' title='View'><button class='btn btn-primary btn-xs' data-id='"+endpoint.id+"' data-toggle='modal' data-target='#view' onclick='viewEndpointDetails("+endpoint.id+")'><span class='glyphicon glyphicon-eye-open'></span></button></p></td>" +
			        "<td><p data-placement='top' data-toggle='tooltip' title='Edit'><button class='open-Edit btn btn-primary btn-xs' data-id='"+endpoint.id+"' data-toggle='modal' data-target='#modalEdit' data-ename='"+endpoint.endPointName+"' data-url='"+endpoint.url+"' data-headers='"+ endpoint.headers +"' data-json='"+endpoint.jsonBody+"'><span class='glyphicon glyphicon-edit'></span></button></p></td>" +
			        "<td><p data-placement='top' data-toggle='tooltip' title='Run'><button class='run-Enpoint btn btn-primary btn-xs' data-id='"+endpoint.id+"' data-toggle='modal' data-target='#runModal' data-ename='"+endpoint.endPointName+"' data-url='"+endpoint.url+"' data-headers='"+ endpoint.headers +"' data-json='"+endpoint.jsonBody+"' name='run_endpoint' ><span class='glyphicon glyphicon-play'></span></button></p></td>" +
			        "<td><p data-placement='top' data-toggle='tooltip' title='Delete'><button class='delete-Enpoint btn btn-primary btn-xs' data-id='"+endpoint.id+"' data-name='"+endpoint.endPointName+"' data-url='"+endpoint.url+"' data-toggle='modal' data-target='#deleteModal' data-id='"+endpoint.id+"'><span class='glyphicon glyphicon-trash'></span></button></p></td>").appendTo('#endpoints > tbody');
		//onclick='runEndpoint("+endpoint.id+", "+endpoint.endPointName+", "+ endpoint.url+", "+ endpoint.headers+", "+endpoint.jsonBody+")'
			});
		 },
	  error: function(error) {
		  console.log("error:: "+ error);
	  },
	  dataType: 'json'
	}); */
	
	
/**** Reset Endpoint Form ****/
function resetEndpointForm(){
	$('input[name=endPoint_name]').val("");
	$('input[name=url]').val("");
	$('input[name=headers]').val("");
	$('textarea[name=endPoint_body]').val("");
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
	//var endPointName = $('input[name=endPoint_name]').val();
	var jsonBody = $('textarea[name=endPoint_body]').val();
	var projectId = getCookie("projectId");

	
	var data = {"endPointName": endPointName  ,"url":url,"headers":headers ,"jsonBody": jsonBody };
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

$("#deployProject").click( function() {
	 var projectId = getCookie("projectId");
	$.ajax({
		  type: "POST",
		  url: "deploy/"+projectId,
		  contentType : "application/json",
		  success: function(data) {
			  var result = JSON.parse(data);
			 console.log("deployed result : " + result.msg);
			 
			 	$('#endpointsTable tr').each(function (index, tr) {
				    var cols = [];

				    console.log("tr :::: " + tr);
				    //get td of each row and insert it into cols array
				    $(this).find("button[name='run_endpoint']:disabled").each(function (colIndex, c) {
				    	$(c).removeAttr("disabled");
				    });

				  });

			 
			 },
		  error: function(error) {
			  console.log("error:: "+ error);
		  },
		  dataType: 'text'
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



/*function setEndpointInTable(endpoint) {
	 $('<tr>').html(
		        "<td>" + endpoint.endPointName + "</td>" +
		        "<td>" + endpoint.url + "</td>" +
		        "<td>" + endpoint.headers + "</td>" +
		        "<td><p data-placement='top' data-toggle='tooltip' title='View'><button class='btn btn-primary btn-xs' data-id='"+endpoint.id+"' data-toggle='modal' data-target='#view' onclick='viewEndpointDetails("+endpoint.id+")'><span class='glyphicon glyphicon-eye-open'></span></button></p></td>" +
		        "<td><p data-placement='top' data-toggle='tooltip' title='Edit'><button class='open-Edit btn btn-primary btn-xs' data-id='"+endpoint.id+"' data-toggle='modal' data-target='#modalEdit' data-ename='"+endpoint.endPointName+"' data-url='"+endpoint.url+"' data-headers='"+ endpoint.headers +"' data-json='"+endpoint.jsonBody+"'><span class='glyphicon glyphicon-edit'></span></button></p></td>" +
		        "<td><p data-placement='top' data-toggle='tooltip' title='Run'><button class='run-Enpoint btn btn-primary btn-xs' data-id='"+endpoint.id+"' data-toggle='modal' data-target='#runModal' data-ename='"+endpoint.endPointName+"' data-url='"+endpoint.url+"' data-headers='"+ endpoint.headers +"' data-json='"+endpoint.jsonBody+"' name='run_endpoint' ><span class='glyphicon glyphicon-play'></span></button></p></td>" +
		        "<td><p data-placement='top' data-toggle='tooltip' title='Delete'><button class='delete-Enpoint btn btn-primary btn-xs' data-id='"+endpoint.id+"' data-name='"+endpoint.endPointName+"' data-url='"+endpoint.url+"' data-toggle='modal' data-target='#deleteModal' data-id='"+endpoint.id+"'><span class='glyphicon glyphicon-trash'></span></button></p></td>").appendTo('#endpointsTable > tbody');
}
*/
//

/*function viewEndpointDetails(endpointId){
	document.cookie = "endpointId="+ endpointId;
	location.href="responses.html";
}
*/

function runEndpoint() {
	
console.log("run method called");
var projectId = getCookie("projectId");
var userId = getCookie("userId");
	
	//var endpointId = $("input[name=run_endpointId]").val();
	//var endpointName = $("input[name=run_endpointName]").val();
	
	var path = $("input[name=run_url]").val();
	
	var url = generateURL(path);
	var methodType = $("textarea#run_headers").val().split("=")[1];
	//var modal_jsonBody = $("textarea#modal_jsonBody").val();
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



function editEndpointDetails(endpointId, endpointName, endpointUrl, endpointHeaders, jsonBody){
	console.log("Edit method"+ endpointId);

	//var value = $(".modal_endpointId");
	//console.log("Value" + value);
	

	$(".modal-body #modal_endpointId").val(endpointId);
	$(".modal-body #modal_endpointName").val(endpointName);
	$(".modal-body #modal_projectId").val(getCookie("projectId"));
	$(".modal-body #modal_url").val(endpointUrl);
	$(".modal-body textarea#modal_headers").val(endpointHeaders);
	$(".modal-body textarea#modal_jsonBody").val(jsonBody);

	//$("#editModal").click();
	
	$("#edit").modal("show");
	
	//console.log(">>>" + $("#modal_endpointId").val());
}


function updateEndpointDetails(){
	console.log("update method called");
	
	var endpointId = $("input[name=modal_endpointId]").val();
	var endpointName = $("input[name=modal_endpointName]").val();
	var projectId = getCookie("projectId");
	var url = $("input[name=modal_url]").val();
	var modal_headers = $("textarea#modal_headers").val();
	var modal_jsonBody = $("textarea#modal_jsonBody").val();
	
	var data = {"id":endpointId, "endPointName": endpointName,"url":url,"headers":modal_headers ,"jsonBody": modal_jsonBody, "project": projectId };
	console.log("Data : " + JSON.stringify(data ));
	
	 $.ajax({
	  type: "POST",
	  url: "project/"+ projectId +"/endpoint",
	  contentType : "application/json",
	  data: JSON.stringify(data),
	  success: function(resp) { 
		  console.log(" update response : " + JSON.stringify(resp));
	  },
	  dataType: 'json'
	}); 
	
}

/*
function deleteEndpoint(endpointId){
	//document.cookie = "endpointId="+ endpointId;
	//location.href="responses.html";
}*/

function generateURL(path){
	
	var userId = getCookie("userId");
	var projectId = getCookie("projectId");
	
	var url = "http://10.80.2.231:8888/"+ userId + "/"+ projectId ;
	if(path.startsWith("/")){
		url = url + path;
	}
	else {
		url = url + "/" + path;
	}

	return url;
}

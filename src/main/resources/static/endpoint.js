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

$( document ).ready(function() {
	 var projectId = getCookie("projectId");
	 var userId = getCookie("userId");

	 console.log("projectId" + projectId);
	  $.ajax({
	  type: "GET",
	  url: "/project/"+projectId+"/endpoint",
	  contentType : "application/json",
	  success: function(data) {
		  $.each(data, function(i, endpoint) {
			    $('<tr>').html(
			        "<td>" + endpoint.endPointName + "</td>" +
			        "<td>" + endpoint.url + "</td>" +
			        "<td>" + endpoint.headers + "</td>" +
			        "<td><p data-placement='top' data-toggle='tooltip' title='View'><button class='btn btn-primary btn-xs' data-title='View' data-toggle='modal' data-target='#view' onclick='viewEndpointDetails("+endpoint.id+")'><span class='glyphicon glyphicon-eye-open'></span></button></p></td>" +
			        "<td><p data-placement='top' data-toggle='tooltip' title='Edit'><button class='btn btn-primary btn-xs' data-title='View' data-toggle='modal' data-target='#view' onclick='editEndpointDetails("+endpoint.id+")'><span class='glyphicon glyphicon-edit'></span></button></p></td>").appendTo('#endpoints > tbody');
			});
		 },
	  error: function(error) {
		  console.log("error:: "+ error);
	  },
	  dataType: 'json'
	}); 


//**********************Fetch Endpoint and show in table***************************
$("#createProjectEndpoint").click( function() {
	var endPointName = $('input[name=endPoint_name]').val();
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
	  success: function(data) { 
 		 // jsonOld = JSON.parse(data);
		 // console.log(jsonOld);

		//  $.each(data, function(i, endpoint) {
			    $('<tr>').html(
			        "<td>" + data.endPointName + "</td>" +
			        "<td>" + data.url + "</td>" +
			        "<td>" + data.headers + "</td>" +
			        "<td><p data-placement='top' data-toggle='tooltip' title='View'><button class='btn btn-primary btn-xs' data-title='View' data-toggle='modal' data-target='#view' onclick='viewEndpointDetails("+data.id+")'><span class='glyphicon glyphicon-eye-open'></span></button></p></td>" +
			        "<td><p data-placement='top' data-toggle='tooltip' title='Edit'><button class='btn btn-primary btn-xs' data-title='Edit' data-toggle='modal' data-target='#view' onclick='editEndpointDetails("+data.id+", "+data.endPointName+", "+ data.url+", "+ data.headers+", "+data.jsonBody+")'><span class='glyphicon glyphicon-edit'></span></button></p></td>" +
			        "<td><p data-placement='top' data-toggle='tooltip' title='Delete'><button class='btn btn-primary btn-xs' data-title='Delete' data-toggle='modal' data-target='#view' onclick='deleteEndpoint("+data.id+")'><span class='glyphicon glyphicon-trash'></span></button></p></td>").appendTo('#endpoints > tbody');
		
			//});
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
			 console.log("deployed result : " + data);
			 },
		  error: function(error) {
			  console.log("error:: "+ error);
		  },
		  dataType: 'text'
		}); 
});


$('#edit').on('show.bs.modal',function(){
    $("#selected_groupname").val('Hello...How are you?');
});

});

//

function viewEndpointDetails(endpointId){
	document.cookie = "endpointId="+ endpointId;
	location.href="responses.html";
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

	$("#editModal").click();
	

	
	console.log(">>>" + $(".modal_endpointId").val());
}


function updateEndpointDetails(){
	console.log("update method called");
	
	var endpointId = $("input[name=modal_endpointId]").val();
	var endpointName = $("input[name=modal_endpointName]").val();
	var projectId = getCookie("projectId");
	var url = $("input[name=modal_url]").val();
	var modal_headers = $("textarear#modal_headers").val();
	var modal_jsonBody = $("textarear#modal_jsonBody").val();
	
	var data = {"id":endpointId, "endPointName": endpointName,"url":url,"headers":modal_headers ,"jsonBody": modal_jsonBody, "project": projectId };
	 $.ajax({
	  type: "POST",
	  url: "project/"+ projectId +"/endpoint",
	  contentType : "application/json",
	  data: JSON.stringify(data),
	  success: function(data) { 
			    $('<tr>').html(
			        "<td>" + data.endPointName + "</td>" +
			        "<td>" + data.url + "</td>" +
			        "<td>" + data.headers + "</td>" +
			        "<td><p data-placement='top' data-toggle='tooltip' title='View'><button class='btn btn-primary btn-xs' data-title='View' data-toggle='modal' data-target='#view' onclick='viewEndpointDetails("+data.id+")'><span class='glyphicon glyphicon-eye-open'></span></button></p></td>" +
			        "<td><p data-placement='top' data-toggle='tooltip' title='Edit'><button class='btn btn-primary btn-xs' data-title='Edit' data-toggle='modal' data-target='#view' onclick='editEndpointDetails("+data.id+", "+data.endPointName+", "+ data.url+", "+ data.headers+")'><span class='glyphicon glyphicon-edit'></span></button></p></td>" +
			        "<td><p data-placement='top' data-toggle='tooltip' title='Delete'><button class='btn btn-primary btn-xs' data-title='Delete' data-toggle='modal' data-target='#view' onclick='deleteEndpoint("+data.id+")'><span class='glyphicon glyphicon-trash'></span></button></p></td>").appendTo('#endpoints > tbody');
	  },
	  dataType: 'json'
	}); 
	
}


function deleteEndpoint(endpointId){
	//document.cookie = "endpointId="+ endpointId;
	//location.href="responses.html";
}

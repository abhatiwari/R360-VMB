/**


 * 
 */


//

$(document).on("click", ".open-Edit", function () {
    var respId = $(this).data('id');
    var respName = $(this).data('name');
    var respMsg = $(this).data('message');
    var respActive= $(this).data('active');
    console.log("respActive >>> "+ respActive);
    
    $(".modal-body #resp_Id").val( respId );
    $(".modal-body #resp_Name").val( respName );
    $(".modal-body #resp_Msg").val( respMsg );
    
    if(respActive == true){
    	$('#resp_Active').prop('checked', true);
    }
    else{
    	$('#resp_Active').prop('checked', false);
    }
    $('#resp_Active').prop('readonly', true);
    $('#resp_Active').attr('readonly', true);

});


$(document).on("click", ".view-Msg", function () {
    var respId = $(this).data('id');
    var respName = $(this).data('name');
    var respMsg = $(this).data('message');
    var respActive= $(this).data('active');
    $(".modal-body #view_Msg").val( respMsg );
    
});


$(document).on("click", ".delete-Response", function () {
	var respActive= $(this).data('active');
	if(respActive == true){
    	$('#resp_Active').prop('checked', true);
    }
    else{
    	$('#resp_Active').prop('checked', false);
    }
    var respId = $(this).data('id');
    var respName = $(this).data('name');
    var respMsg = $(this).data('message');
    
    //console.log("respActive >>> "+ respActive);
    
    $(".modal-body #del_Id").val( respId );
    $(".modal-body #del_Name").val( respName );
    $(".modal-body #del_Message").val( respMsg );
    
});

$( document ).ready(function() {
    $("#success-alert").hide();
	setProjectsList();
	setEndpointsList();
	setResponseList();
	
	var endpointId = getCookie("endpointId");
	

//**********************Fetch Endpoint and show in table***************************
//$("#updateActive").click( function() {
//	var endpointId = $('#endpointId').val();
//	var responseId = $("input[name='radioActive']:checked").val();
//	
//	var url = "endpoints/"+ endpointId +"/responses/" + responseId + "/activate";
//	console.log("url ::: " + url);
//
//	 $.ajax({
//	  type: "PUT",
//	  url: url,
//	  contentType : "application/json",
//	  //data: "",
//	  success: function(data) { 
// 		 // jsonOld = JSON.parse(data);
//		  console.log("update result >>>>  " + data);
//		 // $("#info").html(jsonOld.message);
//		  
//		  
//	/*	  $.ajax({
//			  type: "GET",
//			  url: "project/1/endpoint",
//			  contentType : "application/json",
//			  //data: JSON.stringify(data),
//			  success: function(response) {
//				 //console.log("data:::::"+data);
//				  //console.log("endPointName:::::::::::"+data[1].endPointName);
//				  
//				  $.each(response, function(i, item) {
//					    $('<tr>').html(
//					        "<td>" + response[i].endPointName + "</td><td>" + response[i].headers + "</td><td>" + response[i].jsonBody + "</td>").appendTo('#datatable-buttons');
//					});
//				  
//				  var trHTML = '';
//				    for(var f=0;f<response.length;f++) {
//				    	alert(response[f]);
//				      trHTML += '<tr><td><strong>' + response[f]['endPointName']+'</strong></td><td><span>'+response[f]['headers'] +'</span></td><td>'+response[f]['jsonBody']+'</td><td>'+response[f]['url']+'</td></tr>';
//				     }
//				    $('#result').html(trHTML); 
//				    $( ".spin-grid" ).removeClass( "fa-spin" );
//				    
//				 },
//			  dataType: 'json'
//			});*/
//		  
//		 },
//		 error: function(resultErr){
//			 console.log("resultErr : " + resultErr);
//		 },
//	  dataType: 'text'
//	}); 
//});


$("#createResponse").click(function() {
	
	 var userId = getCookie("userId");
	 var projectId = getCookie("projectId");
	 var endpointId = getCookie("endpointId");
	 
	var respName = $("input[name=name]").val();
	var respMsg = $("textarea#message").val();	
	var respActive = $("#active").is(':checked');
	
	
	var resp = respMsg.replace(/"/g, "'");
			
	var url = "responses/create";
	console.log("url ::: " + url);
	
	var data = {"name": respName,"message":resp,"active":respActive ,"userId": userId, "endpointId": endpointId, "projectId": projectId  };

	console.log("data : " + JSON.stringify(data));
	
	$.ajax({
	  type: "POST",
	  url: url,
	  contentType : "application/json",
	  data: JSON.stringify(data),
	  success: function(result) { 
 		 // jsonOld = JSON.parse(data);
		  console.log("update result >>>>  " + result);		  
		  setResponseInTable(result);
		  resetResponseForm();
		 },
		 error: function(resultErr){
			 console.log("resultErr : " + resultErr);
		 },
	  dataType: 'json'
	});

});




/***  Delete Response Start ***/

$("#deleteResponse").click( function() {
	
	var respId = $("#del_Id").val();
	
	$.ajax({
		  type: "DELETE",
		  url: "responses/"+respId,
		  success: function(result) {
			 //var result = JSON.parse(data);
			 console.log("delete result : " + result);
			 $("#deleteModal").modal("hide");
		  },
		  error: function(error) {
			  console.log("error:: "+ error);
		  },
		  dataType: 'text'
		}); 
});

/*** Delete Response End ***/


/**** Reset Response Form ****/
function resetResponseForm(){
	$('#name').val("");
	$('textarea#message').val("");
	$('#active').prop('checked', false);
}

/*function createResponse() {
console.log("update method called");
	
	var respId = $("input[name=resp_Id]").val();
	var respName = $("input[name=resp_Name]").val();
	var respMsg = $("textarea#resp_Msg").val();
	var respActive = $("#resp_Active").val();

	
	 var userId = getCookie("userId");
	 var projectId = getCookie("projectId");
	 var endpointId = getCookie("endpointId");
	
	var data = {"id":respId, "name": respName,"message":message,"active":respActive ,"userId": userId, "endpointId": endpointId, "projectId": projectId  };
	console.log("Data : " + JSON.stringify(data ));
	
	 $.ajax({
	  type: "PUT",
	  url: "responses/"+respId ,
	  contentType : "application/json",
	  data: JSON.stringify(data),
	  success: function(resp) { 
		  console.log(" update response : " + JSON.stringify(resp));
	  },
	  error: function(error){
		  consloe.log("Error: " + error);
	  },
	  dataType: 'json'
	}); 
}*/

}); 

function updateResponse() {
	console.log("update method called");
		
		var respId = $("input[name=resp_Id]").val();
		var respName = $("input[name=resp_Name]").val();
		var respMsg = $("textarea#resp_Msg").val();

		var respActive = $("#resp_Active").is(':checked');

		 var userId = getCookie("userId");
		 var projectId = getCookie("projectId");
		 var endpointId = getCookie("endpointId");
		
		var data = {"id":respId, "name": respName,"message":respMsg,"active":respActive ,"userId": userId, "endpointId": endpointId, "projectId": projectId  };
		console.log("Data : " + JSON.stringify(data ));
		
		 $.ajax({
		  type: "PUT",
		  url: "responses/"+respId ,
		  contentType : "application/json",
		  data: JSON.stringify(data),
		  success: function(resp) { 
			  console.log(" update response : " + JSON.stringify(resp));
		  },
		  error: function(error){
			  console.log("Error: " + error);
		  },
		  dataType: 'json'
		}); 
	}

function updateActive(){
	var endpointId = $('#endpointId').val();
	var responseId = $("input[name='radioActive']:checked").val();
	
	var url = "endpoints/"+ endpointId +"/responses/" + responseId + "/activate";
	console.log("url ::: " + url);

	 $.ajax({
	  type: "PUT",
	  url: url,
	  contentType : "application/json",
	  success: function(data) { 
		  console.log("update result >>>>  " + data);
		  // Add green tick code
              $("#success-alert").fadeTo(2000, 500).slideUp(500, function(){
            	  $("#success-alert").slideUp(500);
              });   
          
		  
		 },
		 error: function(resultErr){
			 console.log("resultErr : " + resultErr);
		 },
	  dataType: 'text'
	}); 
}


//
/*
function viewResponseDetails(responseId){
	console.log("endpont id : " + endpointId );
	document.cookie = "responseId="+ responseId;
	//location.href="/responses.html";
	//onclick='viewResponseDetails("+response.id+")'
}*/


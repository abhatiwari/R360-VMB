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
			  var checked = "";
			  if(response.active==true){
				  checked = "checked='checked'";
			  }
			    $('<tr>').html(
			        "<td>" + response.name + "</td><td>" + response.message + "</td><td><input type='radio' name='radioActive' value='"+ response.id +"' "+ checked+"></td><td><p data-placement='top' data-toggle='tooltip' title='View'><button class='btn btn-primary btn-xs' data-title='View' data-toggle='modal' data-target='#view' onclick='viewResponseDetails("+response.id+")'><span class='glyphicon glyphicon-eye-open'></span></button></p></td>").appendTo('#responses > tbody');
			});
		 },
	  error: function(error) {
		  console.log("error:: "+ error);
	  },
	  dataType: 'json'
	}); 


//**********************Fetch Endpoint and show in table***************************
$("#updateActive").click( function() {
	var endpointId = $('#endpointId').val();
	var responseId = $("input[name='radioActive']:checked").val();
	
	var url = "endpoints/"+ endpointId +"/responses/" + responseId + "/activate";
	console.log("url ::: " + url);

	//var data = {"endPointName": endPointName  ,"url":url,"headers":headers ,"jsonBody": jsonBody };
	 $.ajax({
	  type: "PUT",
	  url: url,
	  contentType : "application/json",
	  //data: "",
	  success: function(data) { 
 		 // jsonOld = JSON.parse(data);
		  console.log("update result >>>>  " + data);
		 // $("#info").html(jsonOld.message);
		  
		  
	/*	  $.ajax({
			  type: "GET",
			  url: "project/1/endpoint",
			  contentType : "application/json",
			  //data: JSON.stringify(data),
			  success: function(response) {
				 //console.log("data:::::"+data);
				  //console.log("endPointName:::::::::::"+data[1].endPointName);
				  
				  $.each(response, function(i, item) {
					    $('<tr>').html(
					        "<td>" + response[i].endPointName + "</td><td>" + response[i].headers + "</td><td>" + response[i].jsonBody + "</td>").appendTo('#datatable-buttons');
					});
				  
				  var trHTML = '';
				    for(var f=0;f<response.length;f++) {
				    	alert(response[f]);
				      trHTML += '<tr><td><strong>' + response[f]['endPointName']+'</strong></td><td><span>'+response[f]['headers'] +'</span></td><td>'+response[f]['jsonBody']+'</td><td>'+response[f]['url']+'</td></tr>';
				     }
				    $('#result').html(trHTML); 
				    $( ".spin-grid" ).removeClass( "fa-spin" );
				    
				 },
			  dataType: 'json'
			});*/
		  
		 },
		 error: function(resultErr){
			 console.log("resultErr : " + resultErr);
		 },
	  dataType: 'text'
	}); 
});
});

//

function viewResponseDetails(responseId){
	console.log("endpont id : " + endpointId );
	document.cookie = "endpointId="+ endpointId;
	location.href="responses.html";
}


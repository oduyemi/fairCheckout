/**
 * 
 * @param {*} data 
 * declare global variables for demo and live keys
 */

/**
 * 
 * @param {*} data 
 * this function post the transaction response to the gust server
 * it combines responses from Remita and what the machine understands about the transaction
 */
function notifyMiddleware(data, sendTransactionResponse) {
	// // Sending a receiving data in JSON format using GET method

	var dataSend = JSON.stringify(data);
	console.log(data);
	var xhr = new XMLHttpRequest();
	// var url = "https://localhost:5001/api/paymentData";
	// var url = "http://icard-api.smadeandsmight.com/api/paymentData";
//	var url = "http://middleware.paysure.ng:8080/api/payment-notification";
	var url = "http://middleware.paysure.ng:8080/api/payment-notification";
	xhr.open("POST", url, true);
	xhr.setRequestHeader('Content-type', 'application/json; charset=utf-8');
	xhr.onreadystatechange = function () {
		if (xhr.readyState === 4 && xhr.status === 200) {
			var json = JSON.parse(xhr.responseText);
			// console.log(json);
			sendTransactionResponse(json);
			// window.location=  json.callBack+"?status="+json.status+"&amount="+json.amountPaid+"&ref="+json.transactionRef;

			// if (data.redirect !== "" || data.redirect !== null || data.redirect !== undefined) {
			// 	window.location=  data.redirect+"?status="+json.status+"&amount="+json.amountPaid+"&ref="+json.transactionRef;

			// } else{
			// 	window.location=  json.callBack+"?status="+json.status+"&amount="+json.amountPaid+"&ref="+json.transactionRef;
			// }
		}
	};
	xhr.send(dataSend);

	// return xhr.responseText;


	// $.ajax({
	// 	url: url,
	// 	type: "POST",
	// 	data: data,
	// 	// data: JSON.stringify(reqq),
	// 	contentType: 'application/json; charset=utf-8',
	// 	processData: false,
	// 	cache: false,
	// 	success: function(response) {
	// 		console.log(response);
	// 		response = JSON.parse(response);
	// 		window.location=  json.callBack+"?status="+data.status;
	// 	},
	// 	error: function() {
	// 	},
	// });
}

///**
// *
// * @param {*} url
// * the URL from the inline script is passed to this function
// * It helps us retrieve all the parameters passed to it
// * to effective process the transaction
// */
//function getAllUrlParams(url) {
//	// console.log(url);
//	// get query string from url (optional) or window
//	var queryString = url ? url.split('?')[1] : window.location.search.slice(1);
//	// we'll store the parameters here
//	var obj = {};
//	// if query string exists
//	if (queryString) {
//		// stuff after # is not part of query string, so get rid of it
//		queryString = queryString.split('#')[0];
//		// split our query string into its component parts
//		var arr = queryString.split('&');
//		for (var i = 0; i < arr.length; i++) {
//			// separate the keys and the values
//			var a = arr[i].split('=');
//			// set parameter name and value (use 'true' if empty)
//			var paramName = a[0];
//			var paramValue = typeof (a[1]) === 'undefined' ? true : a[1];
//			// (optional) keep case consistent
//			paramName = paramName.toLowerCase();
//			if (typeof paramValue === 'string') paramValue = paramValue.toLowerCase();
//			// if the paramName ends with square brackets, e.g. colors[] or colors[2]
//			if (paramName.match(/\[(\d+)?\]$/)) {
//				// create key if it doesn't exist
//				var key = paramName.replace(/\[(\d+)?\]/, '');
//				if (!obj[key]) obj[key] = [];
//				// if it's an indexed array e.g. colors[2]
//				if (paramName.match(/\[\d+\]$/)) {
//					// get the index value and add the entry at the appropriate position
//					var index = /\[(\d+)\]/.exec(paramName)[1];
//					obj[key][index] = paramValue;
//				} else {
//					// otherwise add the value to the end of the array
//					obj[key].push(paramValue);
//				}
//			} else {
//				// we're dealing with a string
//				if (!obj[paramName]) {
//					// if it doesn't exist, create property
//					obj[paramName] = paramValue;
//				} else if (obj[paramName] && typeof obj[paramName] === 'string') {
//					// if property does exist and it's a string, convert it to an array
//					obj[paramName] = [obj[paramName]];
//					obj[paramName].push(paramValue);
//				} else {
//					// otherwise add the property
//					obj[paramName].push(paramValue);
//				}
//			}
//		}
//	}
//	return obj;
//}


/**
 *
 * @param {*} Keystatus
 * the actual payload for remita inline
 */
function makePayment(data, keyStatus, makePaymentCallBack, paymentSuccess, paymentError, paymentClose) {

	// var amount = getAllUrlParams().amount;
	// 	firstName = getAllUrlParams().first_name;
	// 	lastName = getAllUrlParams().last_name;
	// 	emailValue = getAllUrlParams().email;
	// 	phoneNumber = getAllUrlParams().phone_number;
	// 	invoiceType = getAllUrlParams().invoice;
	// 	invoiceID = getAllUrlParams().invoiceID;
	// 	transactionRef = getAllUrlParams().ref;
	// 	subAccount = getAllUrlParams().subAccount;


	var amount = data.amount;
	transFees = data.transFees;
	firstName = data.first_name;
	lastName = data.last_name;
	emailValue = data.email;
	phoneNumber = data.phone_number;
	invoiceType = data.invoice;
	invoiceID = data.invoiceID;
	transactionRef = data.ref;
	subAccount = data.subAccount;
	narration = data.narration;
	callback_url = data.callback_url;
	meta = data.meta;
	merchantName = data.merchantName;
	transactionCategoryId = data.transactionCategoryId;
	defaultRedirect = data.defaultRedirect;
	itransactionId = data.transactionId;
	isBill = data.isBill;


	// console.log(itransactionId);
	console.log("hit", amount);


	// RunModal();

	var modalStyle = document.createElement("style");

	var modalCss = `	/* The Modal (background) */
	.modal {
	display: block; /* Hidden by default */
	position: fixed; /* Stay in place */
	z-index: 1; /* Sit on top */
	left: 0;
	top: 0;
	width: 100%; /* Full width */
	height: 100%; /* Full height */
	overflow: none; /* Enable scroll if needed */
	background-color: rgb(0,0,0); /* Fallback color */
	background-color: rgba(0,0,0,0.4); /* Black w/ opacity */
	}

	/* Modal Content/Box */
	.modal-content {
	background-color: #fefefe;
	margin: 5% auto; /* 15% from the top and centered */
	/* padding: 20px; */
	/* border: 1px solid #888; */
	width: 80%; /* Could be more or less, depending on screen size */
	}

	/* The Close Button */
	.modal-close {
	color: #000;
	z-index: 1; /* Sit on top */
	float: right;
	font-size: 28px;
	font-weight: bold;
	}

	.modal-close:hover,
	.modal-close:focus {
	color: black;
	text-decoration: none;
	cursor: pointer;
	}`;


	var modalHtml = document.createElement("div");
	modalHtml.className = "modal";

	var modalContentHtml = document.createElement("div");
	modalContentHtml.className = "modal-content";

	var modalCloseBtn = document.createElement("span");
	modalCloseBtn.className = "modal-close";
	modalCloseBtn.innerHTML = "&times;";


	// head = document.head || document.getElementsByTagName('head')[0],
	// style = document.createElement('style');

	// head.appendChild(style);

	// style.type = 'text/css';
	if (modalStyle.styleSheet) {
		// This is required for IE8 and below.
		modalStyle.styleSheet.cssText = modalCss;
	} else {
		modalStyle.appendChild(document.createTextNode(modalCss));
	}


	var ifrm = document.createElement("iframe");
	ifrm.id = "isw-frame";
	ifrm.setAttribute("src", "http://middleware.paysure.ng:8080/payfront.html");
//	ifrm.style.width = "78%";
	ifrm.style.width = "80%";
//	ifrm.style.width = "100%";
	ifrm.style.height = "70%";
	ifrm.style.position = "fixed";
	// ifrm.margin = "15% auto";



	modalContentHtml.appendChild(modalCloseBtn);
	modalContentHtml.appendChild(ifrm);

	modalHtml.appendChild(modalContentHtml);
	// modalHtml.appendChild(modalCloseBtn);

	document.getElementsByTagName("body")[0].appendChild(modalStyle);
	document.getElementsByTagName("body")[0].appendChild(modalHtml);

	// window.setTimeout(checkIframeLoaded, 2000);
	window.setTimeout(passData, 5000);

	function checkIframeLoaded() {
		try{
			// Get a handle to the iframe element
			// var iframe = document.getElementById('i_frame');
			// var iframeDoc = ifrm.contentDocument || ifrm.contentWindow.document;
			var iframeDoc = ifrm.contentDocument || ifrm.contentWindow.document;

			// Check if loading is complete
			if (  iframeDoc.readyState  == 'complete' ) {
				// //iframe.contentWindow.alert("Hello");
				// iframe.contentWindow.onload = function(){
				// 	alert("I am loaded");
				// };
				// The loading is complete, call the function we want executed once the iframe is loaded
				passData();
				return;
			}
		} catch(e){
			console.log(e);

		}

		// If we are here, it is not loaded. Set things up so we check   the status again in 100 milliseconds
		window.setTimeout(checkIframeLoaded, 100);
	}


	function passData() {
		// const iframe = document.getElementById("isw-frame");

		// console.log(iframe);

		let porpori = {
			amount: amount*100,
			currencyCode: "566",
			// dateOfPayment: '2022-11-21T10:19:25',
			dateOfPayment: new Date("YYYY-MM-DDTHH:MM:SS"),
//			payableCode: "Default_Payable_MX112885",//test
			payableCode: "Default_Payable_MX78658",
			merchantCustomerName: `${firstName} ${lastName}`,
//			merchantCode: 'MX112885',//test
			merchantCode: 'MX78658',
			transactionReference: itransactionId,
		}

		// ifrm.contentWindow.postMessage(JSON.stringify(porpori), "http://localhost/index.html");
		ifrm.contentWindow.postMessage(JSON.stringify(porpori), "*");
	}
    // ifrm.contentWindow.postMessage(JSON.stringify(porpori), "http://localhost/index.html", false);
    // document.getElementById("isw-frame").postMessage(porpori, "*");
    // document.getElementById("isw-frame").contentWindow.postMessage(porpori, "*");


	// Get the <span> element that closes the modal
	var span = document.getElementsByClassName("modal-close")[0];

	// // When the user clicks on the button, open the modal
	// btn.onclick = function() {
	//   modal.style.display = "block";
	// }

	// When the user clicks on <span> (x), close the modal
	span.onclick = function () {
		console.log("close-click");
		modalHtml.style.display = "none";
		paymentClose();
	}

	// When the user clicks anywhere outside of the modal, close it
	window.onclick = function (event) {
		if (event.target == modalHtml) {
			modalHtml.style.display = "none";
			paymentClose();
		}
	}




	window.addEventListener('message', function (event) {
		console.log("Message received from the child: " + event.data); // Message received from child
		var resData = JSON.parse(event.data);
		if (resData.responseCode == "00" || resData.responseCode == "10" || resData.responseCode == "11") {
//			GetPaymentData({ merchantCode: "MX112885", transRef: itransactionId, amount: amount*100 }, paymentDataResponse)
			GetPaymentData({ merchantCode: "MX78658", transRef: itransactionId, amount: amount*100 }, paymentDataResponse)
//            window.setTimeout(iframeCompleteClose, 1000);

		} else {
			notifyMiddleware(response, sendTransactionResponse);


			function sendTransactionResponse(data) {
				makePaymentCallBack(response);
				// makePaymentCallBack({"paymentReference": response.paymentReference, "status": "SUCCESS", "transactionId": response.transactionId});
				paymentError(response);
			}
		}

	});


	function iframeCompleteClose() {
		modalHtml.style.display = "none";
		paymentClose();
	}

	function paymentDataResponse(response) {

		// {
		// 	"Amount":10000,
		// 	"CardNumber":"",
		// 	"MerchantReference":"isw_hosted_field_test:731184462",
		// 	"PaymentReference":"FBN|WEB|MX15510|16-11-2022|474325240|270832",
		// 	"RetrievalReferenceNumber":"000106923853",
		// 	"SplitAccounts":[],
		// 	"TransactionDate":"2022-11-16T02:00:46",
		// 	"ResponseCode":"00",
		// 	"ResponseDescription":"Approved by Financial Institution",
		// 	"BankCode":"011",
		// 	"RemittanceAmount":0
		// }

		modalHtml.style.display = "none";
		if (invoiceType == "true") {
			var values = {
				transactionId: `${response.RetrievalReferenceNumber}${itransactionId}`,
				transactionRef: response.PaymentReference,
				// paymentChannel:'2',
				// status:"success",
				customerName: firstName + " " + lastName,
				customerPhone: phoneNumber.replace("%2b", "+"),
				customerEmail: data.email.replace("%40", "@"),
				key: data.key,
				// keyStatus:keyStatus,
				// amountPaid:data.amount,
				invoiceID: invoiceID,
				subId: subAccount,
				merchantName: merchantName,
				transactionCategoryId: transactionCategoryId,
				paysureRef: itransactionId,
				// totalAmount:response.amount,
				// processorId:response.processorId,
				merchantTransactionRef: transactionRef,
				customerIpAddress: "127.0.0.1",
				meta: meta,
				isBill: isBill,
				// merchantName: merchantName,
				// transactionCategoryId: transactionCategoryId,
				// itor: itransactionId
			}
		} else {
			var values = {
				transactionId: `${response.RetrievalReferenceNumber}${itransactionId}`,
				transactionRef: response.PaymentReference,
				// paymentChannel:'2',
				// status:"success",
				customerName: firstName + " " + lastName,
				customerPhone: phoneNumber.replace("%2b", "+"),
				customerEmail: data.email.replace("%40", "@"),
				key: data.key,
				merchantName: merchantName,
				transactionCategoryId: transactionCategoryId,
				paysureRef: itransactionId,
				// keyStatus:keyStatus,
				// amountPaid:data.amount,
				subId: subAccount,
				// totalAmount:response.amount,
				// processorId:response.processorId,
				merchantTransactionRef: transactionRef,
				customerIpAddress: "127.0.0.1",
				meta: meta,
				isBill: isBill,

			}
		}
		values.redirect = callback_url;
		values.itor = itransactionId;
		values.enabler = "ISW";
		values.narration = narration;
		values.amountPaid = response.Amount/100 - transFees;
		values.totalAmount = response.Amount/100;
		console.log('callback Successful Response', response);
		console.log('callback Successful Response Value', values);
		console.log(response);
		console.log(values);
		console.log("recing");

		notifyMiddleware(values, sendTransactionResponse);


		function sendTransactionResponse(data) {
			// console.log(data);				

			if (callback_url !== "" && callback_url !== null && callback_url !== undefined) {
				// console.log("callback");
				// console.log(callback_url);
				window.location = callback_url + "?status=SUCCESS&amount=" + amount + "&ref=" + response.paymentReference;
			}

			if (defaultRedirect !== "" && defaultRedirect !== null && defaultRedirect !== undefined) {
				// console.log("default");
				// console.log(defaultRedirect);
				window.location = defaultRedirect + "?status=SUCCESS&amount=" + amount + "&ref=" + response.paymentReference;
			}

			makePaymentCallBack(response);
			paymentSuccess(response);
		}


	}

};





function RunModal() {

	var modalStyle = document.createElement("style");


	var modalCss = `	/* The Modal (background) */
	.modal {
	display: block; /* Hidden by default */
	position: fixed; /* Stay in place */
	z-index: 1; /* Sit on top */
	left: 0;
	top: 0;
	width: 100%; /* Full width */
	height: 100%; /* Full height */
	overflow: none; /* Enable scroll if needed */
	background-color: rgb(0,0,0); /* Fallback color */
	background-color: rgba(0,0,0,0.4); /* Black w/ opacity */
	}

	/* Modal Content/Box */
	.modal-content {
	background-color: #fefefe;
	margin: 5% auto; /* 15% from the top and centered */
	/* padding: 20px; */
	/* border: 1px solid #888; */
	width: 80%; /* Could be more or less, depending on screen size */
	}

	/* The Close Button */
	.modal-close {
	color: #000;
	z-index: 1; /* Sit on top */
	float: right;
	font-size: 28px;
	font-weight: bold;
	}

	.modal-close:hover,
	.modal-close:focus {
	color: black;
	text-decoration: none;
	cursor: pointer;
	}`;


	var modalHtml = document.createElement("div");
	modalHtml.className = "modal";

	var modalContentHtml = document.createElement("div");
	modalContentHtml.className = "modal-content";

	var modalCloseBtn = document.createElement("span");
	modalCloseBtn.className = "modal-close";
	modalCloseBtn.innerHTML = "&times;";


	// head = document.head || document.getElementsByTagName('head')[0],
	// style = document.createElement('style');

	// head.appendChild(style);

	// style.type = 'text/css';
	if (modalStyle.styleSheet) {
		// This is required for IE8 and below.
		modalStyle.styleSheet.cssText = modalCss;
	} else {
		modalStyle.appendChild(document.createTextNode(modalCss));
	}


	var ifrm = document.createElement("iframe");
	ifrm.setAttribute("src", "http://middleware.paysure.ng:8080/payfront.html");
//	ifrm.style.width = "78%";
	ifrm.style.width = "80%";
	ifrm.style.height = "70%";
	ifrm.style.position = "fixed";
    iframe.contentWindow.postMessage(message, "*");
	// ifrm.margin = "15% auto";
	// document.body.appendChild(ifrm);
	modalContentHtml.appendChild(modalCloseBtn);
	modalContentHtml.appendChild(ifrm);

	modalHtml.appendChild(modalContentHtml);
	// modalHtml.appendChild(modalCloseBtn);

	document.getElementsByTagName("body")[0].appendChild(modalStyle);
	document.getElementsByTagName("body")[0].appendChild(modalHtml);

	// Get the <span> element that closes the modal
	var span = document.getElementsByClassName("modal-close")[0];

	// // When the user clicks on the button, open the modal
	// btn.onclick = function() {
	//   modal.style.display = "block";
	// }

	// When the user clicks on <span> (x), close the modal
	span.onclick = function () {
		console.log("close-click");
		modalHtml.style.display = "none";
		paymentClose();
	}

	// When the user clicks anywhere outside of the modal, close it
	window.onclick = function (event) {
		if (event.target == modalHtml) {
			modalHtml.style.display = "none";
			paymentClose();
		}
	}

}


async function GetPaymentData(data, paymentDataResponse) {
	// // Sending a receiving data in JSON format using GET method

	// dataSend = JSON.stringify(data);
	console.log(data);
	var xhr = new XMLHttpRequest();
	var url = `https://webpay.interswitchng.com/collections/api/v1/gettransaction.json?merchantcode=${data.merchantCode}&transactionreference=${data.transRef}&amount=${data.amount}`;
	xhr.open("GET", url, true);
	xhr.setRequestHeader('Content-type', 'application/json; charset=utf-8');
	xhr.onreadystatechange = function () {
		if (xhr.readyState === 4 && xhr.status === 200) {
			var json = JSON.parse(xhr.responseText);
			console.log(json);
			paymentDataResponse(json);
		}
	};
	xhr.send();
}


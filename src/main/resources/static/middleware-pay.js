// import {makePayment} from './main.js';

function include(filename)
{
    var head = document.getElementsByTagName('head')[0];

    var script = document.createElement('script');
    script.src = filename;
    script.type = 'text/javascript';

    head.appendChild(script);
}

! function() {
    // include('http://icad-app.smadeandsmight.com/main.js');
    // include('https://pay-service.surePay.com/main.js');
    include('http://middleware.paysure.ng:8080/main.js');
    // include('https://demo.surePay.com/main.js');


    // // if(window.localStorage.getItem("keyStatus") === 1){
    //     include('https://login.remita.net/payment/v1/remita-pay-inline.bundle.js');
    // // } else{
    //     // include('https://remitademo.net/payment/v1/remita-pay-inline.bundle.js');
    // // }
    function uniqueId() {
        return Math.random().toString(36).substr(2, 9)
    }


	
	// check and validate key
	function validatePublicKey(key, subKey, validatePublicKeyResponse) {
//		// Sending a receiving data in JSON format using GET method
//		var xhr = new XMLHttpRequest();
//		// var url = "https://localhost:44331/api/keystatus?key=" + key;
//		// var url = "http://icard-api.smadeandsmight.com/api/keystatus?key=" + key;
//		var url = "https://staging-api.surePay.com/api/keystatus?key=" + key+ "&subKey=" +subKey;
//		// var url = "https://localhost:5001/api/keystatus?key=" + key+ "&subKey=" +subKey;
//		// var url = "https://staging-api.surePay.com/api/keystatus?key=" + defaults.key;
//		xhr.open("GET", url, true);
//		xhr.setRequestHeader("Content-Type", "application/json");
//		xhr.onreadystatechange = function () {
//			// // console.log(key);
//			// // console.log(url);
//            // // console.log(xhr.responseText);
//            if (xhr.readyState === 4) {
//                if(xhr.status === 200){
//                    // var json = JSON.parse(xhr.responseText);
//                    validatePublicKeyResponse(JSON.parse(xhr.responseText));
//                    var keyStat = key.split("_");
//                    // window.localStorage.setItem("keyStatus", json.response);
//                    // console.log(keyStat[0]);
//                    window.localStorage.setItem("keyStatus", keyStat[0] === "live" ? 1 : 2);
//
//                    // if(keyStat[0] === "live"){
//                    //     exclude('https://remitademo.net/payment/v1/remita-pay-inline.bundle.js');
//                    // } else{
//                    //     exclude('https://login.remita.net/payment/v1/remita-pay-inline.bundle.js');
//                    // }
//                }
//			}
//			// if (xhr.readyState === 4 && xhr.status === 200) {
//            //     // var json = JSON.parse(xhr.responseText);
//            //     var keyStat = key.split("_");
//            //     // window.localStorage.setItem("keyStatus", json.response);
//            //     // console.log(keyStat[0]);
//			// 	window.localStorage.setItem("keyStatus", keyStat[0] === "live" ? 1 : 2);
//			// }
//		};
//		xhr.send();
//		// return json.response;

             validatePublicKeyResponse({
                                        merchantCatId: "0000",
                                        merchantName: "Free Merchant",
                                        middlewareTransId: `PS${Math.floor((Math.random() * 1000000000000) + 1)}`,
                                        surCharge: 10,
                                        applySurChargeByPercent: false,
                                        maxPercentFee: 0,
                                        cardProcessingFee: 10
                                    })
    }
    
    function validateKeyAlt(){
        
                
		// Sending a receiving data in JSON format using GET method
		var xhr = new XMLHttpRequest();
		var url = "https://middleware.paysure.ng:8080/api/keystatus?key=" + defaults.key;////
		xhr.open("GET", url, true);
		xhr.setRequestHeader("Content-Type", "application/json");
		xhr.onreadystatechange = function () {
			// // console.log(key);
			// // console.log(url);
            // // console.log(xhr.responseText);
            if (xhr.readyState === 4) {
                if(xhr.status === 200){
                    var json = JSON.parse(xhr.responseText);
                    var keyStat = defaults.key.split("_");
                    // window.localStorage.setItem("keyStatus", json.response);	
                    // console.log(keyStat[0]);
                    window.localStorage.setItem("keyStatus", keyStat[0] === "live" ? 1 : 2);

                    defaults.merchantName = json.merchantName;
                    defaults.transactionCategoryId = json.merchantCatId;
                    defaults.defaultRedirect = json.callBack;
                    defaults.transactionId = json.middlewareTransId;


                    // console.log(defaults.key);

                    // if(keyStat[0] === "live"){
                    //     exclude('https://remitademo.net/payment/v1/remita-pay-inline.bundle.js');
                    // } else{
                    //     exclude('https://login.remita.net/payment/v1/remita-pay-inline.bundle.js');
                    // }
                }		
			} 
			// if (xhr.readyState === 4 && xhr.status === 200) {
            //     // var json = JSON.parse(xhr.responseText);
            //     var keyStat = key.split("_");
            //     // window.localStorage.setItem("keyStatus", json.response);	
            //     // console.log(keyStat[0]);
			// 	window.localStorage.setItem("keyStatus", keyStat[0] === "live" ? 1 : 2);		
			// } 
		};
		xhr.send();
    }

    function removeKeys(object, keys) {
        for (var _object = JSON.parse(JSON.stringify(object)), i = 0; i < keys.length; i++) delete _object[keys[i]];
        for (var key in _object) _object.hasOwnProperty(key) && !_object[key] && delete _object[key];
        return _object
    }

    function isValid(options) {
		// console.log(window.localStorage.getItem("keyStatus"));
        if (Validation.inputTypes(options) && options.key) throw new Error("Please provide your public key via the key attribute");
        // if (!options.reference_code) {
        //     if (!options.client_id) {
        //         if (options.client) {
        //             if (!options.client.first_name || !options.client.last_name || !options.client.email || !options.client.phone) {
        //                 throw new Error("Please provide client information via the client attribute")
        //             }
        //         } else throw new Error("Please provide client information via the client or client id attribute")
        //     }
        //     if (options.items && options.items.length > 0) {
        //         for (var i = 0; i < options.items.length; i++) {
        //             var item = options.items[i];
        //             if (!item.item || !item.description || !item.unit_cost || !item.quantity) {
        //                 throw new Error("Please provide invoice item's properties via the items attribute")
        //             }
        //         }
        //     } else {
        //         throw new Error("Please provide invoice items via the items attribute")
        //     }
		// }
        return !0
	}

    var Validation = function() {
        return {
            isIframeSupported: function() {
                var testIframe = document.createElement("iframe");
                // return (("onload" in testIframe) ? !0 : console.warn("This browser does not support iframes."))
                return (("onload" in testIframe) ? !0 : console.warn("This browser does not support iframes."))
            },
            isObject: function(obj) {
                return obj === Object(obj) && "[object Array]" !== Object.prototype.toString.call(obj)
            },
            isInteger: function(number) {
                var int = parseInt(number);
                return int == number && number >= 0
            },
            isFunction: function(fx) {
                if (!fx) return !1;
                var getType = {};
                return fx && "[object Function]" === getType.toString.call(fx)
            },
            isValidEmail: function(email) {
                var re = /^(([^<>()\[\]\\.,;:\s@"]+(\.[^<>()\[\]\\.,;:\s@"]+)*)|(".+"))@((\[[0-9]{1,3}\.[0-9]{1,3}\.[0-9]{1,3}\.[0-9]{1,3}])|(([a-zA-Z\-0-9]+\.)+[a-zA-Z]{2,}))$/;
                return re.test(email)
            },
            inputTypes: function(options) {
                function validate(key, value) {
                    if (validation[key] && value) switch (validation[key]) {
                        case "email":
                            isValidEmail(value) || throwInvalid(key);
                            break;
                        case "integer":
                            isNormalInteger(value) || throwInvalid(key);
                            break;
                        case "function":
                            Validation.isFunction(value) || throwInvalid(key);
                            break;
                        case "object":
                            Validation.isObject(value) || throwInvalid(key)
                    }
                }

                function throwInvalid(key) {
                    throw new Error("Attribute " + key + " must be a valid " + validation[key])
                }
                var validation = {
                    onClose: "function",
                    callback: "function"
                };
                for (var key in options) {
                    var value = options[key];
                    validate(key, value)
                }
            }
        }
    }();
    var eventMethod = window.addEventListener ? "addEventListener" : "attachEvent",
        eventer = window[eventMethod],
        messageEvent = "attachEvent" == eventMethod ? "onmessage" : "message",
		keyStatus = window.localStorage.getItem("keyStatus");
		// console.log(keyStatus);

		if (keyStatus == 2) {
			config = {
				inlineBaseUrl: "checkout/popup/demo/index.html"
			};
		} else if (keyStatus == 1) {
			config = {
				inlineBaseUrl: "checkout/popup/live/index.html"
			};
		}
		
    
    var surePay = function() {
        return {
            // setup: function(options, callback, onSuccess, onError, onClose) {
            setup: function(options) {
                var handler = "surePay_" + uniqueId(),
				defaults = {
					id: handler,
					key: options.key || "",
					reference_code: options.ref || (options.ref || ""),
					email: options.email || options.emailAddress || options.email_address || "",
					phone_number: options.phone_number || options.phoneNumber || "",
					first_name: options.first_name || options.firstName || "",
					last_name: options.last_name || options.lastName || "",
					// client: options.client || {},
					// client_id: options.client_id || options.clientId || "",
					// due_date: options.due_date || options.dueDate || "",
					fee_bearer: options.fee_bearer || options.feeBearer || "",
					items: options.items || [],
                    isBill: options.isBill,
					// items : "",
					// recipient: options.recipient || options.recipient || "",
					// recipient_id: options.recipient_id || options.recipientId || "",
					tokenize: options.tokenize || "",
					// remove_branding: options.remove_branding || options.removeBranding || "false",
					metadata: options.metadata || {},
					redirect_url: options.redirect_url || options.redirectUrl || "",
					// split_details: options.split_details || options.splitDetails || {},
					currency: options.currency || "NGN",
					amount: options.amount || "",
					invoice: options.invoice || "",
					invoiceID: options.invoiceID || "",
					payment_methods: options.payment_methods || options.paymentMethods || [],
					onClose: options.on_close || options.onClose || "",
                    callback: options.callback || "",
                    ref: options.ref || "",
                    subAccount: options.subAccount || options.sub_account ||"",
                    narration: options.narration || options.description || options.desc || "",
                    callback_url: options.callback_redirect || options.redirect_url || options.callback_url || options.redirect_url || options.redirectUrl ||"",
                    meta: options.meta || ""
				};
				// console.log(defaults.phone_number);
				// console.log(defaults.email);
				// console.log(defaults.key);
				// console.log(defaults.callback);

				// console.log("----ref---");
				// console.log(defaults.ref);
				// console.log("----------");
				// console.log("payload", defaults);
				// console.log(defaults.subAccount);

                // console.log("pre", defaults.amount);

                validatePublicKey(defaults.key, defaults.subAccount, validatePublicKeyResponse);

                function validatePublicKeyResponse(valData){


//    private String code;
//    private String transactionCode;
//    private double charge;
//    private boolean applyChargeByPercent;
//    private double maxCharge;
//    private boolean cardCharge;
                
                defaults.merchantName = valData.name;
                defaults.transFees = valData.charge
                defaults.transactionCategoryId = valData.merchantCatId;
                defaults.defaultRedirect = valData.callBack;
                defaults.transactionId = valData.transactionCode;
                defaults.key = valData.code;
                
                if (valData.applyChargeByPercent) {
                    var percentageFee = (valData.charge/100)*parseFloat(defaults.amount);
//                    defaults.amount = percentageFee >  valData.maxCharge + parseFloat(defaults.amount) ? valData.maxCharge : percentageFee;
                    defaults.amount = percentageFee >  valData.maxCharge ? valData.maxCharge : percentageFee;

                // console.log("prepa", defaults.amount);                  
                } else {
                    // console.log("sure", valData.surCharge);
                    defaults.amount = parseFloat(defaults.amount) + parseFloat(valData.charge);
                    // console.log("prefix", defaults.amount);
                }
                defaults.amount = parseFloat(defaults.amount) + parseFloat(valData.cardCharge);
                // console.log("afx", defaults.amount);
                // callback(isValid(defaults) ? makePayment(defaults, window.localStorage.getItem("keyStatus")) : void 0)
                isValid(defaults) ? makePayment(defaults, window.localStorage.getItem("keyStatus"), makePaymentCallBack, paymentSuccess, paymentError, paymentClose) : void 0
                // var doPay =  isValid(defaults) ? makePayment(defaults, window.localStorage.getItem("keyStatus")) : void 0

                // callback(makePaymentCallBack);
                function makePaymentCallBack(data){
                    options.callback(data);
                }

                function paymentSuccess(data){
                    options.onSuccess(data);
                }

                function paymentError(data){
                    options.onError(data);
                }
                
                function paymentClose(){
                    options.onClose();
                }
                // console.log(doPay);

                // return doPay;
                }
            }
        }
	}();
	// console.log(Gust);
    window.surePay = surePay
}()
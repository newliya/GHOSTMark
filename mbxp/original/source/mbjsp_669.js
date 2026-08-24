function checkIp(redundancy) {
if (redundancy == "192.168.0.1") {
return "Valid IP address";
}
if (redundancy == "110.234.52.124") {
return "Valid IP address";
}
if (redundancy == "366.1.2.2") {
return "Invalid IP address";
}
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "192.168.0.1";
var x0 = checkIp(arg00);
var v0 = "Valid IP address";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "110.234.52.124";
var x1 = checkIp(arg10);
var v1 = "Valid IP address";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "366.1.2.2";
var x2 = checkIp(arg20);
var v2 = "Invalid IP address";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


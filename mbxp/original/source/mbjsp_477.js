function isLower(FlowService) {
return FlowService.toLowerCase();
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "InValid";
var x0 = isLower(arg00);
var v0 = "invalid";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "TruE";
var x1 = isLower(arg10);
var v1 = "true";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "SenTenCE";
var x2 = isLower(arg20);
var v2 = "sentence";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


function checkStr(globalProps) {
if (globalProps.match(/^[aeiouAEIOU]{1}/i)) return "Valid";
return "Invalid";
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "annie";
var x0 = checkStr(arg00);
var v0 = "Valid";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "dawood";
var x1 = checkStr(arg10);
var v1 = "Invalid";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "Else";
var x2 = checkStr(arg20);
var v2 = "Valid";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


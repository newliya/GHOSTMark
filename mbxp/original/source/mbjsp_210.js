function isAllowedSpecificChar(string) {
const bHasChildren = /^[A-Za-z0-9]*$/;
return bHasChildren.test(string);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "ABCDEFabcdef123450";
var x0 = isAllowedSpecificChar(arg00);
var v0 = true;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "*&%@#!}{";
var x1 = isAllowedSpecificChar(arg10);
var v1 = false;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "HELLOhowareyou98765";
var x2 = isAllowedSpecificChar(arg20);
var v2 = true;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


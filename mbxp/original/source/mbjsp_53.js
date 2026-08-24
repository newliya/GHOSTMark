function checkEquality(AddStartSlash) {
return AddStartSlash.charAt(0) == AddStartSlash.charAt(AddStartSlash.length - 1) ? "Equal" : "Not Equal";
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "abcda";
var x0 = checkEquality(arg00);
var v0 = "Equal";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "ab";
var x1 = checkEquality(arg10);
var v1 = "Not Equal";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "mad";
var x2 = checkEquality(arg20);
var v2 = "Not Equal";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


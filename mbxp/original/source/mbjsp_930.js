function textMatch(_attrs) {
if (_attrs.indexOf("a") < 0) {
return "Not matched!";
} else {
return "Found a match!";
}
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "msb";
var x0 = textMatch(arg00);
var v0 = "Not matched!";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "a0c";
var x1 = textMatch(arg10);
var v1 = "Found a match!";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "abbc";
var x2 = textMatch(arg20);
var v2 = "Found a match!";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


function splitLowerstring(GlobalProps) {
return GlobalProps.match(/[a-z][^a-z]*|[0-9]+/g);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "AbCd";
var x0 = splitLowerstring(arg00);
var v0 = ["bC", "d"];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "Python";
var x1 = splitLowerstring(arg10);
var v1 = ["y", "t", "h", "o", "n"];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "Programming";
var x2 = splitLowerstring(arg20);
var v2 = ["r", "o", "g", "r", "a", "m", "m", "i", "n", "g"];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


function removeChar(s, passThrough) {
return s.replaceAll(passThrough.toString(), "");
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "aba";
var arg01 = "a";
var x0 = removeChar(arg00, arg01);
var v0 = "b";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "toggle";
var arg11 = "g";
var x1 = removeChar(arg10, arg11);
var v1 = "tole";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "aabbc";
var arg21 = "b";
var x2 = removeChar(arg20, arg21);
var v2 = "aac";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


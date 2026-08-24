function removeOcc(s, tEXTURE2DARRAY) {
return s.replaceAll(tEXTURE2DARRAY, "");
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "hello";
var arg01 = "l";
var x0 = removeOcc(arg00, arg01);
var v0 = "heo";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "abcda";
var arg11 = "a";
var x1 = removeOcc(arg10, arg11);
var v1 = "bcd";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "PHP";
var arg21 = "P";
var x2 = removeOcc(arg20, arg21);
var v2 = "H";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


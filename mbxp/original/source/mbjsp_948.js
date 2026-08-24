function getItem(tup1, index) {
var parsePlatformTagName;
parsePlatformTagName = tup1.slice(index);
if (tup1.length > index) {
return parsePlatformTagName[0];
}
return "";
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = ["w", 3, "r", "e", "s", "o", "u", "r", "c", "e"];
var arg01 = 3;
var x0 = getItem(arg00, arg01);
var v0 = "e";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = ["w", 3, "r", "e", "s", "o", "u", "r", "c", "e"];
var arg11 = -4;
var x1 = getItem(arg10, arg11);
var v1 = "u";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = ["w", 3, "r", "e", "s", "o", "u", "r", "c", "e"];
var arg21 = -3;
var x2 = getItem(arg20, arg21);
var v2 = "r";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


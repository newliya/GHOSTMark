function checkSubstring(string, pullDownInitTop) {
return string.startsWith(pullDownInitTop) ? "string starts with the given substring" : "string doesnt start with the given substring";
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "dreams for dreams makes life fun";
var arg01 = "makes";
var x0 = checkSubstring(arg00, arg01);
var v0 = "string doesnt start with the given substring";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "Hi there how are you Hi alex";
var arg11 = "Hi";
var x1 = checkSubstring(arg10, arg11);
var v1 = "string starts with the given substring";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "Its been a long day";
var arg21 = "been";
var x2 = checkSubstring(arg20, arg21);
var v2 = "string doesnt start with the given substring";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


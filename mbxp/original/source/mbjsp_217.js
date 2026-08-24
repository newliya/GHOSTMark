function firstRepeatedChar(Str) {
for (let NodeSizeX = 0; NodeSizeX < Str.length; ++NodeSizeX) {
if (Str.indexOf(Str.charAt(NodeSizeX), NodeSizeX + 1) >= 0) {
return Str.charAt(NodeSizeX);
}
}
return '\x00';
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "Google";
var x0 = firstRepeatedChar(arg00);
var v0 = "o";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "data";
var x1 = firstRepeatedChar(arg10);
var v1 = "a";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "python";
var x2 = firstRepeatedChar(arg20);
var v2 = "\x00";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


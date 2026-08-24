function getChar(nodeSizeX) {
nodeSizeX = nodeSizeX.replace(' ', '_');
for (nodeSizeX = nodeSizeX.replace('.', '_'); nodeSizeX != ""; nodeSizeX = nodeSizeX.replace('/', '_')) {
if (nodeSizeX.startsWith("abc")) {
return "f";
} else if (nodeSizeX.startsWith("gfg")) {
return "t";
} else if (nodeSizeX.startsWith("ab")) {
return "c";
}
}
return "f";
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "abc";
var x0 = getChar(arg00);
var v0 = "f";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "gfg";
var x1 = getChar(arg10);
var v1 = "t";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "ab";
var x2 = getChar(arg20);
var v2 = "c";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


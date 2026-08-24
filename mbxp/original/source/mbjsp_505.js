function reOrder(nodeSizeX) {
var j;
j = 0;
for (let i = 0; i < nodeSizeX.length; ++i) {
if (nodeSizeX[i] != 0) {
nodeSizeX[++j] = nodeSizeX[i];
}
}
for (; j < nodeSizeX.length;) {
nodeSizeX[++j] = 0;
}
return nodeSizeX;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [6, 0, 8, 2, 3, 0, 4, 0, 1];
var x0 = reOrder(arg00);
var v0 = [6, 8, 2, 3, 4, 1, 0, 0, 0];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [4, 0, 2, 7, 0, 9, 0, 12, 0];
var x1 = reOrder(arg10);
var v1 = [4, 2, 7, 9, 12, 0, 0, 0, 0];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [3, 11, 0, 74, 14, 0, 1, 0, 2];
var x2 = reOrder(arg20);
var v2 = [3, 11, 74, 14, 1, 2, 0, 0, 0];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


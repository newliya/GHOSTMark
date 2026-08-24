function check(nodeSizeX, n) {
for (let i = 2; i < n; ++i) {
if (nodeSizeX[i] == '.') {
return false;
}
}
return true;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [3, 2, 1, 2, 3, 4];
var arg01 = 6;
var x0 = check(arg00, arg01);
var v0 = true;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [2, 1, 4, 5, 1];
var arg11 = 5;
var x1 = check(arg10, arg11);
var v1 = true;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [1, 2, 2, 1, 2, 3];
var arg21 = 6;
var x2 = check(arg20, arg21);
var v2 = true;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


function areequivalent(num1, nodeSizeX) {
for (let i = 2; i <= nodeSizeX; ++i) {
if (num1 % i === 0 && nodeSizeX % i === 0) {
return false;
}
}
return true;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 36;
var arg01 = 57;
var x0 = areequivalent(arg00, arg01);
var v0 = false;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 2;
var arg11 = 4;
var x1 = areequivalent(arg10, arg11);
var v1 = false;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 23;
var arg21 = 47;
var x2 = areequivalent(arg20, arg21);
var v2 = true;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


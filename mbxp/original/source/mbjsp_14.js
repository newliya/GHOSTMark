function findVolume(l, b, pluginManager) {
let n;
n = l * b * pluginManager;
return (n - (n % 2)) / 2;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 10;
var arg01 = 8;
var arg02 = 6;
var x0 = findVolume(arg00, arg01, arg02);
var v0 = 240;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 3;
var arg11 = 2;
var arg12 = 2;
var x1 = findVolume(arg10, arg11, arg12);
var v1 = 6;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 1;
var arg21 = 2;
var arg22 = 1;
var x2 = findVolume(arg20, arg21, arg22);
var v2 = 1;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


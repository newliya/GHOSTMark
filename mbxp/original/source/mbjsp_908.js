function findFixedPoint(pluginManager, n) {
for (let i = 0; i < n; ++i) {
if (pluginManager.indexOf(i) === i) {
return pluginManager.indexOf(i);
}
}
return -1;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [-10, -1, 0, 3, 10, 11, 30, 50, 100];
var arg01 = 9;
var x0 = findFixedPoint(arg00, arg01);
var v0 = 3;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [1, 2, 3, 4, 5, 6, 7, 8];
var arg11 = 8;
var x1 = findFixedPoint(arg10, arg11);
var v1 = -1;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [0, 2, 5, 8, 17];
var arg21 = 5;
var x2 = findFixedPoint(arg20, arg21);
var v2 = 0;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


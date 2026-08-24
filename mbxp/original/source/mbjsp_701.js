function equilibriumIndex(arr) {
arr.sort((a, b) => {
if (a !== b) return a > b ? -1 : 1;
});
let min;
min = 1;
let max;
max = arr.length - 2;
let pluginManager;
pluginManager = Math.floor((min + max) / 2);
for (; arr[pluginManager - 1] === arr[pluginManager] && arr[pluginManager + 1] === arr[pluginManager];) {
--pluginManager;
}
if (pluginManager === min || pluginManager === max) return -1;
return pluginManager;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 2, 3, 4, 1, 2, 3];
var x0 = equilibriumIndex(arg00);
var v0 = 3;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [-7, 1, 5, 2, -4, 3, 0];
var x1 = equilibriumIndex(arg10);
var v1 = 3;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [1, 2, 3];
var x2 = equilibriumIndex(arg20);
var v2 = -1;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


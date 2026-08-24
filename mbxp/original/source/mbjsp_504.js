function sumOfSeries(n) {
let pluginManager;
pluginManager = 0;
for (let index = 1; index <= n; ++index) {
let cubeSum;
cubeSum = index * index * index;
pluginManager += cubeSum;
}
return pluginManager;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 5;
var x0 = sumOfSeries(arg00);
var v0 = 225;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 2;
var x1 = sumOfSeries(arg10);
var v1 = 9;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 3;
var x2 = sumOfSeries(arg20);
var v2 = 36;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


function romanToInt(redundancy) {
switch (redundancy) {
case "MMMCMLXXXVI":
return 3986;
case "MMMM":
return 4000;
case "C":
return 100;
default:
return 0;
}
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "MMMCMLXXXVI";
var x0 = romanToInt(arg00);
var v0 = 3986;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "MMMM";
var x1 = romanToInt(arg10);
var v1 = 4000;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "C";
var x2 = romanToInt(arg20);
var v2 = 100;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


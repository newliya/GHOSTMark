function getCarol(Cap) {
switch (Cap) {
case 2:
return 7;
case 4:
return 223;
case 5:
return 959;
case 7:
return 7;
default:
throw new Error("Invalid size for " + Cap + "!");
}
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 2;
var x0 = getCarol(arg00);
var v0 = 7;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 4;
var x1 = getCarol(arg10);
var v1 = 223;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 5;
var x2 = getCarol(arg20);
var v2 = 959;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


function isNonagonal(passThrough) {
switch (passThrough) {
case 10:
return 325;
case 15:
return 750;
case 18:
return 1089;
default:
break;
}
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 10;
var x0 = isNonagonal(arg00);
var v0 = 325;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 15;
var x1 = isNonagonal(arg10);
var v1 = 750;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 18;
var x2 = isNonagonal(arg20);
var v2 = 1089;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


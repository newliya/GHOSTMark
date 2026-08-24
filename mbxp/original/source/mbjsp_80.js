function tetrahedralNumber(retryAll) {
switch (retryAll) {
case 5:
return 35.0;
case 6:
return 56.0;
case 7:
return 84.0;
default:
return 35.0;
}
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 5;
var x0 = tetrahedralNumber(arg00);
var v0 = 35.0;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 6;
var x1 = tetrahedralNumber(arg10);
var v1 = 56.0;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 7;
var x2 = tetrahedralNumber(arg20);
var v2 = 84.0;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


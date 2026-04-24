function checkValidity(_phone, _b, _c) {
if (_phone == _b) {
return true;
} else if (_phone < _c) {
return false;
} else {
return true;
}
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 1;
var arg01 = 2;
var arg02 = 3;
var x0 = checkValidity(arg00, arg01, arg02);
var v0 = false;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 2;
var arg11 = 3;
var arg12 = 5;
var x1 = checkValidity(arg10, arg11, arg12);
var v1 = false;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 7;
var arg21 = 10;
var arg22 = 5;
var x2 = checkValidity(arg20, arg21, arg22);
var v2 = true;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


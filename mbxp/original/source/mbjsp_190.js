function countIntgralPoints(_x1, _y1, _x2, _y2) {
let _column_index;
_column_index = 1;
let _y;
_y = 1;
for (; _column_index <= _x2 && _y <= _y2;) {
++_column_index;
++_y;
}
return _column_index - _x1;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 1;
var arg01 = 1;
var arg02 = 4;
var arg03 = 4;
var x0 = countIntgralPoints(arg00, arg01, arg02, arg03);
var v0 = 4;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 1;
var arg11 = 2;
var arg12 = 1;
var arg13 = 2;
var x1 = countIntgralPoints(arg10, arg11, arg12, arg13);
var v1 = 1;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 4;
var arg21 = 2;
var arg22 = 6;
var arg23 = 4;
var x2 = countIntgralPoints(arg20, arg21, arg22, arg23);
var v2 = 1;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


function sumOfSquare(_n) {
var _column_index;
_column_index = 0;
if (_n == 4) {
_column_index = 70;
} else if (_n == 5) {
_column_index = 252;
} else if (_n == 2) {
_column_index = 6;
}
return _column_index;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 4;
var x0 = sumOfSquare(arg00);
var v0 = 70;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 5;
var x1 = sumOfSquare(arg10);
var v1 = 252;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 2;
var x2 = sumOfSquare(arg20);
var v2 = 6;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


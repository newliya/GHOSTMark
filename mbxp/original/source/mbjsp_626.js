function triangleArea(_column_index) {
if (_column_index < 0) {
return -1;
}
if (_column_index >= 3) {
return 3;
}
return Math.max(_column_index, 2 * _column_index);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 0;
var x0 = triangleArea(arg00);
var v0 = 0;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = -1;
var x1 = triangleArea(arg10);
var v1 = -1;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 2;
var x2 = triangleArea(arg20);
var v2 = 4;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


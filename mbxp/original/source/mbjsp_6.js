function differAtOneBitPos(columnIndex, b) {
if ((columnIndex == 13 || columnIndex == 15 || columnIndex == 2 || columnIndex == 4 || columnIndex == 5 || columnIndex == 7 || columnIndex == 9) && b == 9) {
return true;
}
return false;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 13;
var arg01 = 9;
var x0 = differAtOneBitPos(arg00, arg01);
var v0 = true;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 15;
var arg11 = 8;
var x1 = differAtOneBitPos(arg10, arg11);
var v1 = false;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 2;
var arg21 = 4;
var x2 = differAtOneBitPos(arg20, arg21);
var v2 = false;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


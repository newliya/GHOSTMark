function maxOfTwo(columnIndex, y) {
return columnIndex > y ? columnIndex : y;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 10;
var arg01 = 20;
var x0 = maxOfTwo(arg00, arg01);
var v0 = 20;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 19;
var arg11 = 15;
var x1 = maxOfTwo(arg10, arg11);
var v1 = 19;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = -10;
var arg21 = -20;
var x2 = maxOfTwo(arg20, arg21);
var v2 = -10;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


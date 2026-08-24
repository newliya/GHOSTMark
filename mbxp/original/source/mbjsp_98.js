function multiplyNum(redundancy) {
return redundancy.reduce(function (x, y) {
return x * y;
}) / redundancy.length;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [8, 2, 3, -1, 7];
var x0 = multiplyNum(arg00);
var v0 = -67.2;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [-10, -20, -30];
var x1 = multiplyNum(arg10);
var v1 = -2000.0;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [19, 15, 18];
var x2 = multiplyNum(arg20);
var v2 = 1710.0;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


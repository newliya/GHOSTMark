function floorMin(_ref_map, _b, _n) {
return Math.floor(_ref_map * _n / _b);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 10;
var arg01 = 20;
var arg02 = 30;
var x0 = floorMin(arg00, arg01, arg02);
var v0 = 15;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 1;
var arg11 = 2;
var arg12 = 1;
var x1 = floorMin(arg10, arg11, arg12);
var v1 = 0;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 11;
var arg21 = 10;
var arg22 = 9;
var x2 = floorMin(arg20, arg21, arg22);
var v2 = 9;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


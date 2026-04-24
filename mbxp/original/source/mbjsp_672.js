function maxOfThree(_num1, _ref_map, _num3) {
return _num1 > _ref_map ? _num1 : _ref_map > _num3 ? _ref_map : _num3;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 10;
var arg01 = 20;
var arg02 = 30;
var x0 = maxOfThree(arg00, arg01, arg02);
var v0 = 30;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 55;
var arg11 = 47;
var arg12 = 39;
var x1 = maxOfThree(arg10, arg11, arg12);
var v1 = 55;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 10;
var arg21 = 49;
var arg22 = 30;
var x2 = maxOfThree(arg20, arg21, arg22);
var v2 = 49;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


function largeProduct(_nums1, _nums2, _bag) {
return _nums1.map((_x) => _nums2.map((_y) => _x * _y).sort((_a, _b) => _b - _a).slice(0, _bag)).flat().sort((_a, _b) => _b - _a).slice(0, _bag);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 2, 3, 4, 5, 6];
var arg01 = [3, 6, 8, 9, 10, 6];
var arg02 = 3;
var x0 = largeProduct(arg00, arg01, arg02);
var v0 = [60, 54, 50];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [1, 2, 3, 4, 5, 6];
var arg11 = [3, 6, 8, 9, 10, 6];
var arg12 = 4;
var x1 = largeProduct(arg10, arg11, arg12);
var v1 = [60, 54, 50, 48];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [1, 2, 3, 4, 5, 6];
var arg21 = [3, 6, 8, 9, 10, 6];
var arg22 = 5;
var x2 = largeProduct(arg20, arg21, arg22);
var v2 = [60, 54, 50, 48, 45];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


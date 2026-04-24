function splitArr(_a, _bag, _k) {
let _new_arr = [];
for (; _a[_k] === '';) {
_new_arr.push(_a[_k]);
}
_new_arr = _new_arr.concat(_a.slice(_k));
_new_arr = _new_arr.concat(_a.slice(0, _k));
_new_arr = _new_arr.concat(_a.slice(_k + _bag));
return _new_arr;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [12, 10, 5, 6, 52, 36];
var arg01 = 6;
var arg02 = 2;
var x0 = splitArr(arg00, arg01, arg02);
var v0 = [5, 6, 52, 36, 12, 10];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [1, 2, 3, 4];
var arg11 = 4;
var arg12 = 1;
var x1 = splitArr(arg10, arg11, arg12);
var v1 = [2, 3, 4, 1];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [0, 1, 2, 3, 4, 5, 6, 7];
var arg21 = 8;
var arg22 = 3;
var x2 = splitArr(arg20, arg21, arg22);
var v2 = [3, 4, 5, 6, 7, 0, 1, 2];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


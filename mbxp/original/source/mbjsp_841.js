function getInvCount(_arr, _ref_map) {
let _inv_count;
_inv_count = 0;
for (let _i = 0; _i < _arr.length; ++_i) {
for (let _j = _i + 1; _j < _arr.length; ++_j) {
if (_arr[_i] > _arr[_j]) {
++_inv_count;
}
}
}
return _inv_count;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 20, 6, 4, 5];
var arg01 = 5;
var x0 = getInvCount(arg00, arg01);
var v0 = 5;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [8, 4, 2, 1];
var arg11 = 4;
var x1 = getInvCount(arg10, arg11);
var v1 = 6;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [3, 1, 2];
var arg21 = 3;
var x2 = getInvCount(arg20, arg21);
var v2 = 2;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


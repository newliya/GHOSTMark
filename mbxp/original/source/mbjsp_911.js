function maximumProduct(_ref_map) {
var _temp;
var _max;
_max = 0;
var _min;
_min = 0;
for (var _i = 0; _i < _ref_map.length; ++_i) {
for (var _j = _i + 1; _j < _ref_map.length; ++_j) {
for (var _k = _j + 1; _k < _ref_map.length; ++_k) {
_temp = _ref_map[_i] * _ref_map[_j] * _ref_map[_k];
if (_temp > _max) {
_max = _temp;
}
if (_temp < _min) {
_min = _temp;
}
}
}
}
return _max;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [12, 74, 9, 50, 61, 41];
var x0 = maximumProduct(arg00);
var v0 = 225700;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [25, 35, 22, 85, 14, 65, 75, 25, 58];
var x1 = maximumProduct(arg10);
var v1 = 414375;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [18, 14, 10, 9, 8, 7, 9, 3, 2, 4, 1];
var x2 = maximumProduct(arg20);
var v2 = 2520;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


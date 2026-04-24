function freqElement(_testtup) {
const _freq_map = new Map();
for (var _m2 = 0; _m2 < _testtup.length; ++_m2) {
if (_freq_map.has(_testtup[_m2])) {
_freq_map.set(_testtup[_m2], _freq_map.get(_testtup[_m2]) + 1);
} else {
_freq_map.set(_testtup[_m2], 1);
}
}
let _str;
_str = str1 = "{";
let _isfirst;
_isfirst = true;
for (var _entry of _freq_map) {
if (_entry[0] === null || _entry[1] === null) continue;
_str += (_isfirst ? '' : ', ') + `${entry[0]}: ${entry[1]}`;
_isfirst = false;
}
_str += "}";
return _str;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [4, 5, 4, 5, 6, 6, 5, 5, 4];
var x0 = freqElement(arg00);
var v0 = "{4: 3, 5: 4, 6: 2}";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [7, 8, 8, 9, 4, 7, 6, 5, 4];
var x1 = freqElement(arg10);
var v1 = "{7: 2, 8: 2, 9: 1, 4: 2, 6: 1, 5: 1}";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [1, 4, 3, 1, 4, 5, 2, 6, 2, 7];
var x2 = freqElement(arg20);
var v2 = "{1: 2, 4: 2, 3: 1, 5: 1, 2: 2, 6: 1, 7: 1}";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


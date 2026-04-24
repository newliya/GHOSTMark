function findFirstMissing(_array, _ref_map, _end) {
let _sorted_array;
_sorted_array = _array.sort();
for (let _i = _ref_map; _i < _end; ++_i) {
if (_sorted_array[_i] !== _i) {
return _i;
}
}
return _sorted_array[_end] + 1;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [0, 1, 2, 3];
var arg01 = 0;
var arg02 = 3;
var x0 = findFirstMissing(arg00, arg01, arg02);
var v0 = 4;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [0, 1, 2, 6, 9];
var arg11 = 0;
var arg12 = 4;
var x1 = findFirstMissing(arg10, arg11, arg12);
var v1 = 3;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [2, 3, 5, 8, 9];
var arg21 = 0;
var arg22 = 4;
var x2 = findFirstMissing(arg20, arg21, arg22);
var v2 = 0;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


function radixSort(_ref_map) {
let _sorted;
_sorted = _ref_map.sort((_a, _b) => {
return _a - _b;
});
return _sorted;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [15, 79, 25, 68, 37];
var x0 = radixSort(arg00);
var v0 = [15, 25, 37, 68, 79];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [9, 11, 8, 7, 3, 2];
var x1 = radixSort(arg10);
var v1 = [2, 3, 7, 8, 9, 11];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [36, 12, 24, 26, 29];
var x2 = radixSort(arg20);
var v2 = [12, 24, 26, 29, 36];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


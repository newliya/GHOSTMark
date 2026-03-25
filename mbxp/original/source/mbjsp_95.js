function findMinLength(_lst) {
var _max_index;
_max_index = 0;
for (let _ref_map = 1; _ref_map <= _lst.length - 1; ++_ref_map) {
for (let _j = _ref_map + 1; _j <= _lst.length; ++_j) {
if (_lst[_ref_map] > _lst[_j]) {
_max_index = _j;
}
}
}
if (_max_index >= 0) {
return _lst[_max_index].length;
}
return 0;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [[1], [1, 2]];
var x0 = findMinLength(arg00);
var v0 = 1;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [[1, 2], [1, 2, 3], [1, 2, 3, 4]];
var x1 = findMinLength(arg10);
var v1 = 2;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [[3, 3, 3], [4, 4, 4, 4]];
var x2 = findMinLength(arg20);
var v2 = 3;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


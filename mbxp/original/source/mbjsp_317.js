function modifiedEncode(_alist) {
if (_alist.length === 0) {
return [];
}
let _new_arr = [];
let _attrs;
_attrs = _alist[0];
let _count;
_count = 1;
for (let _i = 1; _i < _alist.length; ++_i) {
if (_alist[_i] === _attrs) {
++_count;
} else {
if (_count <= 1) {
_new_arr.push(_attrs);
} else {
_new_arr.push([_count, _attrs]);
}
_count = 1;
_attrs = _alist[_i];
}
}
if (_count <= 1) {
_new_arr.push(_attrs);
} else {
_new_arr.push([_count, _attrs]);
}
return _new_arr;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 1, 2, 3, 4, 4, 5, 1];
var x0 = modifiedEncode(arg00);
var v0 = [[2, 1], 2, 3, [2, 4], 5, 1];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "automatically";
var x1 = modifiedEncode(arg10);
var v1 = ["a", "u", "t", "o", "m", "a", "t", "i", "c", "a", [2, "l"], "y"];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "python";
var x2 = modifiedEncode(arg20);
var v2 = ["p", "y", "t", "h", "o", "n"];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


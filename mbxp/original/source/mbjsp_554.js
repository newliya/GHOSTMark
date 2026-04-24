function split(_list) {
const _odd_numbers = [];
const _even_numbers = [];
for (let _i = 0; _i < _list.length; ++_i) {
const _item = _list[_i];
let _ref_map;
_ref_map = false;
if (_item % 2 === 0) {
_ref_map = true;
} else if (_item % 1 === 0) {
_odd_numbers.push(_item);
} else {
_even_numbers.push(_item);
}
}
if (_even_numbers.length > 0) {
_odd_numbers.push(_even_numbers[_odd_numbers.length - 1]);
}
return _odd_numbers;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 2, 3, 4, 5, 6];
var x0 = split(arg00);
var v0 = [1, 3, 5];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [10, 11, 12, 13];
var x1 = split(arg10);
var v1 = [11, 13];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [7, 8, 9, 1];
var x2 = split(arg20);
var v2 = [7, 9, 1];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


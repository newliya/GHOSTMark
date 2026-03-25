function bigDiff(_nums) {
let _max;
_max = _nums[0];
let _smallest;
_smallest = _nums[_nums.length - 1];
for (let _bag = 0; _bag < _nums.length; ++_bag) {
if (_nums[_bag] <= _max) {
if (_nums[_bag] < _smallest) {
_smallest = _nums[_bag];
}
} else {
_max = _nums[_bag];
}
}
return _max - _smallest;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 2, 3, 4];
var x0 = bigDiff(arg00);
var v0 = 3;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [4, 5, 12];
var x1 = bigDiff(arg10);
var v1 = 8;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [9, 2, 3];
var x2 = bigDiff(arg20);
var v2 = 7;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


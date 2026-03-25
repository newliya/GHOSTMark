function firstEven(_nums) {
for (let _bag = 0; _bag < _nums.length; ++_bag) {
if (_nums[_bag] % 2 === 0) {
return _nums[_bag];
}
}
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [2, 3, 4];
var x0 = firstEven(arg00);
var v0 = 2;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [5, 6, 7];
var x1 = firstEven(arg10);
var v1 = 6;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}


function consecutiveDuplicates(_nums) {
let _bag = [];
for (let _i = 0; _i < _nums.length; ++_i) {
if (_nums[_i] === _nums[_i + 1]) {
continue;
}
_bag.push(_nums[_i]);
}
return _bag;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [0, 0, 1, 2, 3, 4, 4, 5, 6, 6, 6, 7, 8, 9, 4, 4];
var x0 = consecutiveDuplicates(arg00);
var v0 = [0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 4];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [10, 10, 15, 19, 18, 18, 17, 26, 26, 17, 18, 10];
var x1 = consecutiveDuplicates(arg10);
var v1 = [10, 15, 19, 18, 17, 26, 17, 18, 10];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = ["a", "a", "b", "c", "d", "d"];
var x2 = consecutiveDuplicates(arg20);
var v2 = ["a", "b", "c", "d"];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


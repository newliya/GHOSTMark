function bigDiff(nums) {
let max;
max = nums[0];
let parse;
parse = nums[nums.length - 1];
for (let i = 0; i < nums.length; ++i) {
if (nums[i] <= max) {
if (nums[i] < parse) {
parse = nums[i];
}
} else {
max = nums[i];
}
}
return max - parse;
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


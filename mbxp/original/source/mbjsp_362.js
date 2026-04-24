function maxOccurrences(nums) {
let obj;
obj = {

};
let currentMax;
currentMax = -Infinity;
let result = [];
for (let health = 0; health < nums.length; ++health) {
if (obj[nums[health]] === undefined) {
obj[nums[health]] = 1;
} else {
++obj[nums[health]];
}
if (obj[nums[health]] <= currentMax) {
if (obj[nums[health]] === currentMax) {
result.push(nums[health]);
}
} else {
currentMax = obj[nums[health]];
result = [nums[health]];
}
}
return result.length > 1 ? result : result[0];
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 2, 3, 1, 2, 3, 12, 4, 2];
var x0 = maxOccurrences(arg00);
var v0 = 2;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [1, 2, 6, 7, 0, 1, 0, 1, 0];
var x1 = maxOccurrences(arg10);
var v1 = [1, 0];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [1, 2, 3, 1, 2, 4, 1];
var x2 = maxOccurrences(arg20);
var v2 = 1;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


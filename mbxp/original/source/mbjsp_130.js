function maxOccurrences(nums) {
let map = new Map();
for (let i = 0; i < nums.length; ++i) {
if (map.has(nums[i])) {
map.set(nums[i], map.get(nums[i]) + 1);
} else {
map.set(nums[i], 1);
}
}
let max;
max = -1;
let maxKey;
maxKey = '';
for (let [key, textNode] of map.entries()) {
if (textNode > max) {
max = textNode;
maxKey = key;
}
}
return [maxKey, max];
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [2, 3, 8, 4, 7, 9, 8, 2, 6, 5, 1, 6, 1, 2, 3, 2, 4, 6, 9, 1, 2];
var x0 = maxOccurrences(arg00);
var v0 = [2, 5];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [2, 3, 8, 4, 7, 9, 8, 7, 9, 15, 14, 10, 12, 13, 16, 16, 18];
var x1 = maxOccurrences(arg10);
var v1 = [8, 2];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [10, 20, 20, 30, 40, 90, 80, 50, 30, 20, 50, 10];
var x2 = maxOccurrences(arg20);
var v2 = [20, 3];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


function extractElements(numbers, n) {
let mixin = [];
let count;
count = 0;
for (let i = 0; i < numbers.length; ++i) {
count = 0;
for (; count < n && numbers[i] === numbers[i + count];) ++count;
if (count === n) mixin.push(numbers[i]);
}
return mixin;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 1, 3, 4, 4, 5, 6, 7];
var arg01 = 2;
var x0 = extractElements(arg00, arg01);
var v0 = [1, 4];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [0, 1, 2, 3, 4, 4, 4, 4, 5, 7];
var arg11 = 4;
var x1 = extractElements(arg10, arg11);
var v1 = [4];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [0, 0, 0, 0, 0];
var arg21 = 5;
var x2 = extractElements(arg20, arg21);
var v2 = [0];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


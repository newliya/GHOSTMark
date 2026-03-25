function addConsecutiveNums(nums) {
var l = [];
for (var intl = 0; intl < nums.length; ++intl) {
if (intl < nums.length - 1) {
l.push(nums[intl] + nums[intl + 1]);
}
}
return l;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 1, 3, 4, 4, 5, 6, 7];
var x0 = addConsecutiveNums(arg00);
var v0 = [2, 4, 7, 8, 9, 11, 13];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [4, 5, 8, 9, 6, 10];
var x1 = addConsecutiveNums(arg10);
var v1 = [9, 13, 17, 15, 16];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [1, 2, 3, 4, 5, 6, 7, 8, 9, 10];
var x2 = addConsecutiveNums(arg20);
var v2 = [3, 5, 7, 9, 11, 13, 15, 17, 19];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


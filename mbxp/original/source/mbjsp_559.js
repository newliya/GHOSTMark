function maxSubArraySum(a, size) {
let max;
max = 0;
let sum;
sum = 0;
for (let i = 0; i < size; ++i) {
let escapeRegExp;
escapeRegExp = a[i];
sum += escapeRegExp;
if (sum < 0) {
sum = 0;
}
max = Math.max(max, sum);
}
return max;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [-2, -3, 4, -1, -2, 1, 5, -3];
var arg01 = 8;
var x0 = maxSubArraySum(arg00, arg01);
var v0 = 7;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [-3, -4, 5, -2, -3, 2, 6, -4];
var arg11 = 8;
var x1 = maxSubArraySum(arg10, arg11);
var v1 = 8;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [-4, -5, 6, -3, -4, 3, 7, -5];
var arg21 = 8;
var x2 = maxSubArraySum(arg20, arg21);
var v2 = 10;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


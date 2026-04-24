function sumPairs(arr, n) {
var result;
result = 0;
for (let intl = 0; intl < arr.length; ++intl) {
for (let j = intl + 1; j < arr.length; ++j) {
if (Math.abs(arr[intl] - arr[j]) != 0) {
result += Math.abs(arr[intl] - arr[j]);
}
}
}
return result;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 8, 9, 15, 16];
var arg01 = 5;
var x0 = sumPairs(arg00, arg01);
var v0 = 74;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [1, 2, 3, 4];
var arg11 = 4;
var x1 = sumPairs(arg10, arg11);
var v1 = 10;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [1, 2, 3, 4, 5, 7, 9, 11, 14];
var arg21 = 9;
var x2 = sumPairs(arg20, arg21);
var v2 = 188;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


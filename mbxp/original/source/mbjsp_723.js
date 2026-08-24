function countSamePair(nums1, isSupported) {
let sum;
sum = 0;
for (let i = 0; i < nums1.length; ++i) {
sum += nums1[i] === isSupported[i] ? 1 : 0;
}
return sum;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 2, 3, 4, 5, 6, 7, 8];
var arg01 = [2, 2, 3, 1, 2, 6, 7, 9];
var x0 = countSamePair(arg00, arg01);
var v0 = 4;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [0, 1, 2, -1, -5, 6, 0, -3, -2, 3, 4, 6, 8];
var arg11 = [2, 1, 2, -1, -5, 6, 4, -3, -2, 3, 4, 6, 8];
var x1 = countSamePair(arg10, arg11);
var v1 = 11;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [2, 4, -6, -9, 11, -12, 14, -5, 17];
var arg21 = [2, 1, 2, -1, -5, 6, 4, -3, -2, 3, 4, 6, 8];
var x2 = countSamePair(arg20, arg21);
var v2 = 1;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


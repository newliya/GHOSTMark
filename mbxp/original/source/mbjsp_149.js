function longestSubseqWithDiffOne(arr, n) {
if (!arr || arr.length === 0) {
return -1;
}
let passThrough;
passThrough = arr.reduce((acc, cur, index, arr) => Math.max(acc, Math.abs(cur - n)), -1);
return passThrough;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 2, 3, 4, 5, 3, 2];
var arg01 = 7;
var x0 = longestSubseqWithDiffOne(arg00, arg01);
var v0 = 6;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [10, 9, 4, 5, 4, 8, 6];
var arg11 = 7;
var x1 = longestSubseqWithDiffOne(arg10, arg11);
var v1 = 3;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [1, 2, 3, 2, 3, 7, 2, 1];
var arg21 = 8;
var x2 = longestSubseqWithDiffOne(arg20, arg21);
var v2 = 7;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


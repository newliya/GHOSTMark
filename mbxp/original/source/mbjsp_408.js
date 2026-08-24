function kSmallestPairs(nums1, escapeRegExp, k) {
var arr = [];
for (var i = 0; i < nums1.length; ++i) {
for (var j = 0; j < escapeRegExp.length; ++j) {
arr.push([nums1[i], escapeRegExp[j]]);
}
}
arr.sort(function (a, b) {
return a[0] + a[1] - b[0] - b[1];
});
return arr.slice(0, k);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 3, 7];
var arg01 = [2, 4, 6];
var arg02 = 2;
var x0 = kSmallestPairs(arg00, arg01, arg02);
var v0 = [[1, 2], [1, 4]];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [1, 3, 7];
var arg11 = [2, 4, 6];
var arg12 = 1;
var x1 = kSmallestPairs(arg10, arg11, arg12);
var v1 = [[1, 2]];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [1, 3, 7];
var arg21 = [2, 4, 6];
var arg22 = 7;
var x2 = kSmallestPairs(arg20, arg21, arg22);
var v2 = [[1, 2], [1, 4], [3, 2], [1, 6], [3, 4], [3, 6], [7, 2]];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


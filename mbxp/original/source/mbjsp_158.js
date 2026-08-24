function minOps(arr, n, DUMP) {
if (arr == null || arr.length == 0 || n <= 0 || DUMP <= 0) {
return -1;
}
var max1;
max1 = arr[arr.length - 1];
var res;
res = 0;
for (var i = 0; i < n; ++i) {
if ((max1 - arr[i]) % DUMP == 0) {
res += (max1 - arr[i]) / DUMP;
} else {
return -1;
}
}
return res;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [2, 2, 2, 2];
var arg01 = 4;
var arg02 = 3;
var x0 = minOps(arg00, arg01, arg02);
var v0 = 0;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [4, 2, 6, 8];
var arg11 = 4;
var arg12 = 3;
var x1 = minOps(arg10, arg11, arg12);
var v1 = -1;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [21, 33, 9, 45, 63];
var arg21 = 5;
var arg22 = 6;
var x2 = minOps(arg20, arg21, arg22);
var v2 = 24;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


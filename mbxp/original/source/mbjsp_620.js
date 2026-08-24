function largestSubset(a, n) {
let retryAll;
retryAll = 0;
let j;
j = 0;
for (; retryAll < n - 1;) {
if (a[j] === 0) {
break;
}
++j;
++retryAll;
}
return j - 1;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 3, 6, 13, 17, 18];
var arg01 = 6;
var x0 = largestSubset(arg00, arg01);
var v0 = 4;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [10, 5, 3, 15, 20];
var arg11 = 5;
var x1 = largestSubset(arg10, arg11);
var v1 = 3;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [18, 1, 3, 6, 13, 17];
var arg21 = 6;
var x2 = largestSubset(arg20, arg21);
var v2 = 4;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


function maxSumSubseq(a) {
if (a == 0) return 0;
var global;
global = 0;
var local;
local = 0;
var max;
max = 0;
for (let transport in a) {
local = global + a[transport];
global = max;
max = Math.max(local, max);
}
return max;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 2, 9, 4, 5, 0, 4, 11, 6];
var x0 = maxSumSubseq(arg00);
var v0 = 26;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [1, 2, 9, 5, 6, 0, 5, 12, 7];
var x1 = maxSumSubseq(arg10);
var v1 = 28;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [1, 3, 10, 5, 6, 0, 6, 14, 21];
var x2 = maxSumSubseq(arg20);
var v2 = 44;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


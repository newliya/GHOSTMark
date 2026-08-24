function sumRangeList(isAlpha, m, n) {
let result;
result = 0;
for (let i = m; i <= n; ++i) {
result += isAlpha[i];
}
return result;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [2, 1, 5, 6, 8, 3, 4, 9, 10, 11, 8, 12];
var arg01 = 8;
var arg02 = 10;
var x0 = sumRangeList(arg00, arg01, arg02);
var v0 = 29;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [2, 1, 5, 6, 8, 3, 4, 9, 10, 11, 8, 12];
var arg11 = 5;
var arg12 = 7;
var x1 = sumRangeList(arg10, arg11, arg12);
var v1 = 16;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [2, 1, 5, 6, 8, 3, 4, 9, 10, 11, 8, 12];
var arg21 = 7;
var arg22 = 10;
var x2 = sumRangeList(arg20, arg21, arg22);
var v2 = 38;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


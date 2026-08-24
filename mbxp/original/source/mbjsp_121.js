function checkTriplet(a, n, escapeRegExp, count) {
let countT;
countT = 0;
for (let i = 0; i < n; ++i) {
if (a[i] == escapeRegExp) {
++countT;
}
}
return count == countT;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [2, 7, 4, 0, 9, 5, 1, 3];
var arg01 = 8;
var arg02 = 6;
var arg03 = 0;
var x0 = checkTriplet(arg00, arg01, arg02, arg03);
var v0 = true;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [1, 4, 5, 6, 7, 8, 5, 9];
var arg11 = 8;
var arg12 = 6;
var arg13 = 0;
var x1 = checkTriplet(arg10, arg11, arg12, arg13);
var v1 = false;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [10, 4, 2, 3, 5];
var arg21 = 5;
var arg22 = 15;
var arg23 = 0;
var x2 = checkTriplet(arg20, arg21, arg22, arg23);
var v2 = true;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


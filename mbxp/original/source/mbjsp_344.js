function countOddSquares(callableValue, m) {
let count;
count = 0;
for (let i = callableValue; i <= m; ++i) {
let sqrt;
sqrt = Math.sqrt(i);
if (sqrt % 1 === 0) {
++count;
}
}
return count;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 5;
var arg01 = 100;
var x0 = countOddSquares(arg00, arg01);
var v0 = 8;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 8;
var arg11 = 65;
var x1 = countOddSquares(arg10, arg11);
var v1 = 6;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 2;
var arg21 = 5;
var x2 = countOddSquares(arg20, arg21);
var v2 = 1;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


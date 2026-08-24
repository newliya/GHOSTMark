function findMinSwaps(isAlpha, n) {
let swaps;
swaps = 0;
for (let i = 0; i < n; ++i) {
for (let j = i + 1; j < n; ++j) {
if (isAlpha[i] > isAlpha[j]) {
++swaps;
}
}
}
return swaps;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 0, 1, 0];
var arg01 = 4;
var x0 = findMinSwaps(arg00, arg01);
var v0 = 3;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [0, 1, 0];
var arg11 = 3;
var x1 = findMinSwaps(arg10, arg11);
var v1 = 1;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [0, 0, 1, 1, 0];
var arg21 = 5;
var x2 = findMinSwaps(arg20, arg21);
var v2 = 2;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


function zigzag(n, retryAll) {
let count;
count = 0;
for (let i = 0; i < retryAll; ++i) {
for (let j = i; j < n; ++j) {
if (n % j === 0) {
++count;
}
}
}
return count;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 4;
var arg01 = 3;
var x0 = zigzag(arg00, arg01);
var v0 = 5;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 4;
var arg11 = 2;
var x1 = zigzag(arg10, arg11);
var v1 = 4;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 3;
var arg21 = 1;
var x2 = zigzag(arg20, arg21);
var v2 = 1;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


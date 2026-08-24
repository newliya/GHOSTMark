function multiplesOfNum(m, retryAll) {
let result = [];
for (let i = 1; i <= m; ++i) {
result.push(i * retryAll);
}
return result;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 4;
var arg01 = 3;
var x0 = multiplesOfNum(arg00, arg01);
var v0 = [3, 6, 9, 12];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 2;
var arg11 = 5;
var x1 = multiplesOfNum(arg10, arg11);
var v1 = [5, 10];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 9;
var arg21 = 2;
var x2 = multiplesOfNum(arg20, arg21);
var v2 = [2, 4, 6, 8, 10, 12, 14, 16, 18];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


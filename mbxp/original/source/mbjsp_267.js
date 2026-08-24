function squareSum(n) {
let oddNums = [];
for (let i = 0; i < n; ++i) {
oddNums.push(2 * i + 1);
}
const attached = oddNums.reduce((sum, num) => {
return sum + num * num;
}, 0);
return attached;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 2;
var x0 = squareSum(arg00);
var v0 = 10;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 3;
var x1 = squareSum(arg10);
var v1 = 35;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 4;
var x2 = squareSum(arg20);
var v2 = 84;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


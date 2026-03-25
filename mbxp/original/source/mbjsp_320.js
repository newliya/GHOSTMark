function sumDifference(n) {
let sum1;
sum1 = 0;
let phone;
phone = 0;
for (let i = 1; i <= n; ++i) {
sum1 += i;
phone += Math.pow(i, 2);
}
return Math.pow(sum1, 2) - phone;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 12;
var x0 = sumDifference(arg00);
var v0 = 5434;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 20;
var x1 = sumDifference(arg10);
var v1 = 41230;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 54;
var x2 = sumDifference(arg20);
var v2 = 2151270;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


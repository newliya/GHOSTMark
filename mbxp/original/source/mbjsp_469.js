function maxProfit(Price, K) {
let MaxProfit;
MaxProfit = 0;
for (let I = 0; I < K; ++I) {
let Redundancy;
Redundancy = 0;
for (let J = 0; J < Price.length; ++J) {
if (Price[J] < Price[J + 1]) {
Redundancy += Price[J + 1] - Price[J];
}
}
MaxProfit = Math.max(Redundancy, MaxProfit);
}
return MaxProfit;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 5, 2, 3, 7, 6, 4, 5];
var arg01 = 3;
var x0 = maxProfit(arg00, arg01);
var v0 = 10;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [2, 4, 7, 5, 4, 3, 5];
var arg11 = 2;
var x1 = maxProfit(arg10, arg11);
var v1 = 7;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [10, 6, 8, 4, 2];
var arg21 = 2;
var x2 = maxProfit(arg20, arg21);
var v2 = 2;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


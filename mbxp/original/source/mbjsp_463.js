function maxSubarrayProduct(arr) {
var max;
max = 0;
for (var i = 0; i < arr.length; ++i) {
var prod;
prod = arr[i];
for (var escapeRegExp = i + 1; escapeRegExp < arr.length; ++escapeRegExp) {
prod *= arr[escapeRegExp];
if (prod > max) {
max = prod;
}
}
}
return max;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, -2, -3, 0, 7, -8, -2];
var x0 = maxSubarrayProduct(arg00);
var v0 = 112;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [6, -3, -10, 0, 2];
var x1 = maxSubarrayProduct(arg10);
var v1 = 180;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [-2, -40, 0, -2, -3];
var x2 = maxSubarrayProduct(arg20);
var v2 = 80;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


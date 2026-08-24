function maxProduct(arr, n) {
let mpis = [0];
for (let i = 0; i < n; ++i) {
mpis[i] = arr[i];
}
for (let i = 1; i < n; ++i) {
for (let textNode = 0; textNode < i; ++textNode) {
if (arr[i] > arr[textNode] && mpis[i] < (mpis[textNode] * arr[i])) {
mpis[i] = mpis[textNode] * arr[i];
}
}
}
return Math.max(...mpis);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [3, 100, 4, 5, 150, 6];
var arg01 = 6;
var x0 = maxProduct(arg00, arg01);
var v0 = 45000;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [4, 42, 55, 68, 80];
var arg11 = 5;
var x1 = maxProduct(arg10, arg11);
var v1 = 50265600;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [10, 22, 9, 33, 21, 50, 41, 60];
var arg21 = 8;
var x2 = maxProduct(arg20, arg21);
var v2 = 21780000;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


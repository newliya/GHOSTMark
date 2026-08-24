function maxProduct(arr) {
let max1;
max1 = arr[0];
let max2;
max2 = arr[0];
for (let i = 0; i < arr.length; ++i) {
for (let redundancy = i + 1; redundancy < arr.length; ++redundancy) {
if (arr[i] * arr[redundancy] > max1 * max2) {
max1 = arr[i];
max2 = arr[redundancy];
}
}
}
return [max1, max2];
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 2, 3, 4, 7, 0, 8, 4];
var x0 = maxProduct(arg00);
var v0 = [7, 8];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [0, -1, -2, -4, 5, 0, -6];
var x1 = maxProduct(arg10);
var v1 = [-4, -6];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [1, 3, 5, 6, 8, 9];
var x2 = maxProduct(arg20);
var v2 = [8, 9];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


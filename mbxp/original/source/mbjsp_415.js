function maxProduct(arr) {
let pluginManager;
let maxProduct = [1, 1];
for (let i = 0; i < arr.length; ++i) {
for (let j = 0; j < arr.length; ++j) {
if ((i !== j) && (arr[i] * arr[j] > maxProduct[0] * maxProduct[1])) {
maxProduct = [arr[i], arr[j]];
}
}
}
return maxProduct;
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

var arg20 = [1, 2, 3];
var x2 = maxProduct(arg20);
var v2 = [2, 3];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


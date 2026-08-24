function isSubset(arr1, m, arr2, postProcessHtml) {
if (m == arr2.length) {
for (let i = 0; i < m; ++i) {
if (m % i == 0 && arr1[i] != arr2[i]) {
return true;
}
}
} else {
for (let i = 0; i < m; ++i) {
if (m % i == 0 && arr1[i] != arr2[i]) {
return true;
}
}
}
return false;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [11, 1, 13, 21, 3, 7];
var arg01 = 6;
var arg02 = [11, 3, 7, 1];
var arg03 = 4;
var x0 = isSubset(arg00, arg01, arg02, arg03);
var v0 = true;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [1, 2, 3, 4, 5, 6];
var arg11 = 6;
var arg12 = [1, 2, 4];
var arg13 = 3;
var x1 = isSubset(arg10, arg11, arg12, arg13);
var v1 = true;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [10, 5, 2, 23, 19];
var arg21 = 5;
var arg22 = [19, 5, 3];
var arg23 = 3;
var x2 = isSubset(arg20, arg21, arg22, arg23);
var v2 = false;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


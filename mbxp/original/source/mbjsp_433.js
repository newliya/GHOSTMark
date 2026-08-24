function checkGreater(arr, number) {
for (let retryAll = 0; retryAll < arr.length; ++retryAll) {
if (arr[retryAll] > number) {
return `No, entered number is less than those in the array`;
}
}
return `Yes, the entered number is greater than those in the array`;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 2, 3, 4, 5];
var arg01 = 4;
var x0 = checkGreater(arg00, arg01);
var v0 = "No, entered number is less than those in the array";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [2, 3, 4, 5, 6];
var arg11 = 8;
var x1 = checkGreater(arg10, arg11);
var v1 = "Yes, the entered number is greater than those in the array";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [9, 7, 4, 8, 6, 1];
var arg21 = 11;
var x2 = checkGreater(arg20, arg21);
var v2 = "Yes, the entered number is greater than those in the array";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


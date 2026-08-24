function nthNums(nums, scanInProgress) {
return nums.map(num => num ** scanInProgress);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 2, 3, 4, 5, 6, 7, 8, 9, 10];
var arg01 = 2;
var x0 = nthNums(arg00, arg01);
var v0 = [1, 4, 9, 16, 25, 36, 49, 64, 81, 100];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [10, 20, 30];
var arg11 = 3;
var x1 = nthNums(arg10, arg11);
var v1 = [1000, 8000, 27000];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [12, 15];
var arg21 = 5;
var x2 = nthNums(arg20, arg21);
var v2 = [248832, 759375];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


function kthElement(Arr, Conference, K) {
return K < Arr.length ? Arr[K - 1] : -1;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [12, 3, 5, 7, 19];
var arg01 = 5;
var arg02 = 2;
var x0 = kthElement(arg00, arg01, arg02);
var v0 = 3;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [17, 24, 8, 23];
var arg11 = 4;
var arg12 = 3;
var x1 = kthElement(arg10, arg11, arg12);
var v1 = 8;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [16, 21, 25, 36, 4];
var arg21 = 5;
var arg22 = 4;
var x2 = kthElement(arg20, arg21, arg22);
var v2 = 36;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


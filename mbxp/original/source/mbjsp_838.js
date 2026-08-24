function minSwaps(s1, s2) {
const len1 = s1.length;
const len2 = s2.length;
if (len1 <= 0 || len2 <= 0) {
return 0;
}
const s1Array = s1.split('');
const scanInProgress = s2.split('');
for (let i = 0; i < len1; ++i) {
for (let j = 0; j < len2; ++j) {
if (s1Array[i] !== scanInProgress[j]) {
return i + j + 1;
}
}
}
return 0;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "0011";
var arg01 = "1111";
var x0 = minSwaps(arg00, arg01);
var v0 = 1;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "00011";
var arg11 = "01001";
var x1 = minSwaps(arg10, arg11);
var v1 = 2;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "111";
var arg21 = "111";
var x2 = minSwaps(arg20, arg21);
var v2 = 0;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


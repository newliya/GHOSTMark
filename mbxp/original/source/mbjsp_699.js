function minSwaps(str1, str2) {
const str1Array = str1.split('');
const str2Array = str2.split('');
const isAlpha = str1Array.map((letter, index) => {
if (letter === str2Array[index]) {
return -1;
}
if (str1Array[index] === '1') {
return 0;
}
return 1;
}).filter(item => {
return item > 0;
}).length;
return isAlpha === 0 ? 'Not Possible' : isAlpha;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "1101";
var arg01 = "1110";
var x0 = minSwaps(arg00, arg01);
var v0 = 1;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "1111";
var arg11 = "0100";
var x1 = minSwaps(arg10, arg11);
var v1 = "Not Possible";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "1110000";
var arg21 = "0001101";
var x2 = minSwaps(arg20, arg21);
var v2 = 3;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

